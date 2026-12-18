package com.travelsphere.places;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Multi-provider IP-geolocation service with TTL in-memory caching.
 * Handles loopback/private IPs by querying the host's public WAN IP directly.
 */
@Service
public class IpGeolocationService {
    private static final Logger log = LoggerFactory.getLogger(IpGeolocationService.class);
    private static final String IP_API_BASE = "http://ip-api.com/json/";
    private static final String GEOJS_URL = "https://get.geojs.io/v1/ip/geo.json";
    private static final String IPWHOIS_BASE = "https://ipwho.is/";
    private static final Duration TTL = Duration.ofMinutes(30);

    private final ObjectMapper mapper = new ObjectMapper();
    private final Map<String, CacheEntry> cache = new ConcurrentHashMap<>();

    public record IpGeolocationResult(double lat, double lon, String city, String source) {
        public IpGeolocationResult(double lat, double lon, String city) {
            this(lat, lon, city, "cloud-ip");
        }
    }

    private record CacheEntry(IpGeolocationResult result, long expiresAt) {}

    public IpGeolocationResult lookup(String ip) {
        boolean isLocalOrPrivate = isLocalOrPrivateIp(ip);
        String cacheKey = isLocalOrPrivate ? "SELF_PUBLIC_IP" : ip.trim();

        long now = System.currentTimeMillis();
        CacheEntry cached = cache.get(cacheKey);
        if (cached != null && cached.expiresAt() > now) {
            log.debug("⚡ [IP-GEO CACHE HIT] {} -> {}", cacheKey, cached.result());
            return cached.result();
        }

        // Provider 1: ip-api.com (no IP path when running on localhost/LAN so it resolves public IP)
        IpGeolocationResult result = queryIpApi(isLocalOrPrivate ? "" : ip.trim());
        // Provider 2: geojs.io fallback
        if (result == null) {
            result = queryGeoJs(isLocalOrPrivate ? "" : ip.trim());
        }
        // Provider 3: ipwho.is fallback
        if (result == null) {
            result = queryIpWhoIs(isLocalOrPrivate ? "" : ip.trim());
        }

        if (result != null) {
            cache.put(cacheKey, new CacheEntry(result, now + TTL.toMillis()));
            log.info("📍 Resolved IP [{}] → ({}, {}, {}) via {}", cacheKey, result.lat(), result.lon(), result.city(), result.source());
        }
        return result;
    }

    private IpGeolocationResult queryIpApi(String cleanIp) {
        try {
            String endpoint = cleanIp.isEmpty()
                    ? IP_API_BASE
                    : IP_API_BASE + URLEncoder.encode(cleanIp, StandardCharsets.UTF_8);
            HttpURLConnection conn = openConnection(endpoint);
            if (conn.getResponseCode() != 200) {
                return null;
            }
            JsonNode root = mapper.readTree(conn.getInputStream());
            if (!"success".equalsIgnoreCase(root.path("status").asText())) {
                log.warn("ip-api returned failure for [{}]: {}", cleanIp, root.path("message").asText());
                return null;
            }
            double lat = root.path("lat").asDouble();
            double lon = root.path("lon").asDouble();
            String city = formatCityRegion(root.path("city").asText(""), root.path("regionName").asText(""));
            return new IpGeolocationResult(lat, lon, city, "ip-api");
        } catch (Exception e) {
            log.debug("ip-api lookup skipped for [{}]: {}", cleanIp, e.getMessage());
            return null;
        }
    }

    private IpGeolocationResult queryGeoJs(String cleanIp) {
        try {
            String endpoint = cleanIp.isEmpty()
                    ? GEOJS_URL
                    : "https://get.geojs.io/v1/ip/geo/" + URLEncoder.encode(cleanIp, StandardCharsets.UTF_8) + ".json";
            HttpURLConnection conn = openConnection(endpoint);
            if (conn.getResponseCode() != 200) {
                return null;
            }
            JsonNode root = mapper.readTree(conn.getInputStream());
            String latStr = root.path("latitude").asText("");
            String lonStr = root.path("longitude").asText("");
            if (latStr.isBlank() || lonStr.isBlank()) return null;

            double lat = Double.parseDouble(latStr);
            double lon = Double.parseDouble(lonStr);
            String city = formatCityRegion(root.path("city").asText(""), root.path("region").asText(""));
            return new IpGeolocationResult(lat, lon, city, "geojs");
        } catch (Exception e) {
            log.debug("geojs lookup skipped for [{}]: {}", cleanIp, e.getMessage());
            return null;
        }
    }

    private IpGeolocationResult queryIpWhoIs(String cleanIp) {
        try {
            String endpoint = cleanIp.isEmpty()
                    ? IPWHOIS_BASE
                    : IPWHOIS_BASE + URLEncoder.encode(cleanIp, StandardCharsets.UTF_8);
            HttpURLConnection conn = openConnection(endpoint);
            if (conn.getResponseCode() != 200) {
                return null;
            }
            JsonNode root = mapper.readTree(conn.getInputStream());
            if (!root.path("success").asBoolean(false)) {
                return null;
            }
            double lat = root.path("latitude").asDouble();
            double lon = root.path("longitude").asDouble();
            String city = formatCityRegion(root.path("city").asText(""), root.path("region").asText(""));
            return new IpGeolocationResult(lat, lon, city, "ipwho.is");
        } catch (Exception e) {
            log.debug("ipwho.is lookup skipped for [{}]: {}", cleanIp, e.getMessage());
            return null;
        }
    }

    private HttpURLConnection openConnection(String endpoint) throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URI(endpoint).toURL().openConnection();
        conn.setConnectTimeout(3500);
        conn.setReadTimeout(4000);
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", "TravelSphere-IpGeo/2.0");
        return conn;
    }

    private String formatCityRegion(String city, String region) {
        if (city != null && !city.isBlank()) {
            if (region != null && !region.isBlank() && !region.equalsIgnoreCase(city)) {
                return city + ", " + region;
            }
            return city;
        }
        return (region != null && !region.isBlank()) ? region : "Detected Area";
    }

    protected boolean isLocalOrPrivateIp(String ip) {
        if (ip == null || ip.isBlank()) return true;
        String clean = ip.trim();
        return clean.equals("127.0.0.1")
                || clean.equals("::1")
                || clean.equals("0:0:0:0:0:0:0:1")
                || clean.startsWith("192.168.")
                || clean.startsWith("10.")
                || clean.startsWith("172.16.") || clean.startsWith("172.17.") || clean.startsWith("172.18.")
                || clean.startsWith("172.19.") || clean.startsWith("172.2") || clean.startsWith("172.30.")
                || clean.startsWith("172.31.");
    }

    public void seedCacheForTesting(String key, IpGeolocationResult result) {
        cache.put(key, new CacheEntry(result, System.currentTimeMillis() + TTL.toMillis()));
    }

    public void clearCache() {
        cache.clear();
    }
}
