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
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CloudPlaceService {

    private static final Logger log = LoggerFactory.getLogger(CloudPlaceService.class);
    private static final Duration CACHE_TTL = Duration.ofMinutes(45);
    private static final int MAX_CACHE_ENTRIES = 500;
    private static final List<String> OVERPASS_ENDPOINTS = List.of(
            "https://overpass-api.de/api/interpreter",
            "https://overpass.kumi.systems/api/interpreter"
    );

    private final ObjectMapper objectMapper = new ObjectMapper();

    private record CachedEntry(List<Place> places, long expiresAtMs) {
        boolean isExpired(long nowMs) {
            return nowMs >= expiresAtMs;
        }
    }

    private record CachedGeoName(String areaName, long expiresAtMs) {
        boolean isExpired(long nowMs) {
            return nowMs >= expiresAtMs;
        }
    }

    // In-memory cache for deep cloud place searches
    private final Map<String, CachedEntry> cloudCache = new ConcurrentHashMap<>();
    // In-memory cache for reverse geocoding
    private final Map<String, CachedGeoName> geoNameCache = new ConcurrentHashMap<>();

    private final AtomicLong cacheHits = new AtomicLong(0);
    private final AtomicLong cacheMisses = new AtomicLong(0);

    /**
     * Deep search from Cloud OpenStreetMap Overpass & Nominatim APIs with in-memory TTL caching.
     */
    public List<Place> fetchDeepPlacesFromCloud(double latitude, double longitude, double radiusKm) {
        String cacheKey = getCacheKey(latitude, longitude, radiusKm);
        long now = System.currentTimeMillis();

        // 1. Check in-memory Cache First (sub-millisecond instant response)
        CachedEntry existing = cloudCache.get(cacheKey);
        if (existing != null && !existing.isExpired(now)) {
            cacheHits.incrementAndGet();
            log.info("⚡ [CACHE HIT] Serving {} deep cloud places from in-memory cache for key: {}",
                    existing.places().size(), cacheKey);
            return recomputeDistances(existing.places(), latitude, longitude);
        }

        if (existing != null) {
            cloudCache.remove(cacheKey);
        }
        cacheMisses.incrementAndGet();

        log.info("☁️ [CLOUD SEARCH] Querying cloud for micro-destinations around ({}, {}) within {}km...",
                latitude, longitude, radiusKm);

        List<Place> discovered = new ArrayList<>();

        // 2. Fetch deep nodes/ways from Overpass API (OpenStreetMap Cloud)
        try {
            List<Place> overpassResults = queryOverpassApi(latitude, longitude, radiusKm);
            if (overpassResults != null && !overpassResults.isEmpty()) {
                discovered.addAll(overpassResults);
            }
        } catch (Exception ex) {
            log.warn("Cloud Overpass search fallback: {}", ex.getMessage());
        }

        // 3. Fallback to Nominatim reverse POI if Overpass returned nothing
        if (discovered.isEmpty()) {
            try {
                List<Place> nominatimResults = queryNominatimPoi(latitude, longitude);
                if (nominatimResults != null && !nominatimResults.isEmpty()) {
                    discovered.addAll(nominatimResults);
                }
            } catch (Exception ex) {
                log.warn("Cloud Nominatim search fallback: {}", ex.getMessage());
            }
        }

        // 4. Store discovered places in cache memory with TTL & size eviction
        if (!discovered.isEmpty()) {
            evictIfNeeded(now);
            List<Place> immutable = Collections.unmodifiableList(discovered);
            cloudCache.put(cacheKey, new CachedEntry(immutable, now + CACHE_TTL.toMillis()));
            log.info("💾 [CACHE STORED] Cached {} deep cloud places for key: {} (TTL: {}m)",
                    discovered.size(), cacheKey, CACHE_TTL.toMinutes());
        }

        return discovered;
    }

    /**
     * Reverse geocodes coordinates to a readable city/area name via Nominatim with in-memory caching.
     */
    public String reverseGeocode(double lat, double lon) {
        double qLat = Math.round(lat * 100.0) / 100.0;
        double qLon = Math.round(lon * 100.0) / 100.0;
        String key = String.format(Locale.US, "%.2f_%.2f", qLat, qLon);
        long now = System.currentTimeMillis();

        CachedGeoName cached = geoNameCache.get(key);
        if (cached != null && !cached.isExpired(now)) {
            return cached.areaName();
        }

        try {
            String urlStr = String.format(Locale.US,
                    "https://nominatim.openstreetmap.org/reverse?format=json&lat=%f&lon=%f&zoom=13",
                    lat, lon);
            HttpURLConnection conn = (HttpURLConnection) new URI(urlStr).toURL().openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(3500);
            conn.setReadTimeout(4500);
            conn.setRequestProperty("User-Agent", "TravelSphere-Discovery/2.0");

            if (conn.getResponseCode() == 200) {
                JsonNode root = objectMapper.readTree(conn.getInputStream());
                JsonNode addr = root.path("address");
                String area = firstNonBlank(
                        addr.path("city").asText(""),
                        addr.path("town").asText(""),
                        addr.path("village").asText(""),
                        addr.path("suburb").asText(""),
                        addr.path("municipality").asText(""),
                        addr.path("state_district").asText(""),
                        addr.path("state").asText("")
                );
                if (area != null && !area.isBlank()) {
                    String state = addr.path("state").asText("");
                    String formatted = (!state.isBlank() && !area.equalsIgnoreCase(state))
                            ? area + ", " + state
                            : area;
                    geoNameCache.put(key, new CachedGeoName(formatted, now + CACHE_TTL.toMillis()));
                    return formatted;
                }
            }
        } catch (Exception ex) {
            log.debug("Reverse geocode fallback for ({}, {}): {}", lat, lon, ex.getMessage());
        }
        return String.format(Locale.US, "GPS (%.3f, %.3f)", lat, lon);
    }

    /**
     * Forward geocodes an area, city, or pincode to coordinates via OpenStreetMap Nominatim.
     */
    public Optional<double[]> geocodeArea(String query) {
        if (query == null || query.isBlank()) return Optional.empty();
        try {
            String urlStr = "https://nominatim.openstreetmap.org/search?format=json&limit=1&q="
                    + URLEncoder.encode(query.trim(), StandardCharsets.UTF_8);
            HttpURLConnection conn = (HttpURLConnection) new URI(urlStr).toURL().openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(3500);
            conn.setReadTimeout(4500);
            conn.setRequestProperty("User-Agent", "TravelSphere-Discovery/2.0");

            if (conn.getResponseCode() == 200) {
                JsonNode root = objectMapper.readTree(conn.getInputStream());
                if (root.isArray() && !root.isEmpty()) {
                    double lat = root.get(0).path("lat").asDouble();
                    double lon = root.get(0).path("lon").asDouble();
                    return Optional.of(new double[]{lat, lon});
                }
            }
        } catch (Exception ex) {
            log.debug("Forward geocode failed for [{}]: {}", query, ex.getMessage());
        }
        return Optional.empty();
    }

    private List<Place> recomputeDistances(List<Place> cachedPlaces, double exactLat, double exactLon) {
        return cachedPlaces.stream()
                .map(p -> p.withDistance(exactLat, exactLon))
                .sorted(Comparator.comparingDouble(p -> p.distanceKm() != null ? p.distanceKm() : Double.MAX_VALUE))
                .toList();
    }

    private void evictIfNeeded(long now) {
        cloudCache.entrySet().removeIf(e -> e.getValue().isExpired(now));
        geoNameCache.entrySet().removeIf(e -> e.getValue().isExpired(now));
        if (cloudCache.size() >= MAX_CACHE_ENTRIES) {
            Iterator<String> it = cloudCache.keySet().iterator();
            int toRemove = Math.max(1, cloudCache.size() - MAX_CACHE_ENTRIES + 20);
            while (it.hasNext() && toRemove > 0) {
                it.next();
                it.remove();
                toRemove--;
            }
        }
    }

    private String getCacheKey(double lat, double lon, double radiusKm) {
        // Quantize coordinates to ~2km grid so nearby coordinates share the same cache
        double qLat = Math.round(lat * 50.0) / 50.0;
        double qLon = Math.round(lon * 50.0) / 50.0;
        double effectiveRadius = Math.min(Math.max(radiusKm, 5.0), 30.0);
        return String.format(Locale.US, "%.2f_%.2f_%d", qLat, qLon, (int) effectiveRadius);
    }

    protected List<Place> queryOverpassApi(double lat, double lon, double radiusKm) throws Exception {
        int radiusMeters = (int) Math.min(Math.max(radiusKm, 5.0) * 1000, 30000); // 5km to 30km window
        String query = String.format(Locale.US,
                "[out:json][timeout:6];" +
                "(" +
                "  nwr[\"tourism\"~\"attraction|viewpoint|museum|artwork|picnic_site|camp_site|gallery|zoo|theme_park\"](around:%d,%f,%f);" +
                "  nwr[\"historic\"](around:%d,%f,%f);" +
                "  nwr[\"natural\"~\"waterfall|peak|cave_entrance|spring|beach|cliff\"](around:%d,%f,%f);" +
                "  nwr[\"leisure\"~\"nature_reserve|park|garden\"][\"name\"](around:%d,%f,%f);" +
                "  nwr[\"amenity\"=\"place_of_worship\"][\"name\"](around:%d,%f,%f);" +
                ");" +
                "out center 60;",
                radiusMeters, lat, lon,
                radiusMeters, lat, lon,
                radiusMeters, lat, lon,
                radiusMeters, lat, lon,
                radiusMeters, lat, lon
        );

        for (String base : OVERPASS_ENDPOINTS) {
            try {
                String endpoint = base + "?data=" + URLEncoder.encode(query, StandardCharsets.UTF_8);
                HttpURLConnection conn = (HttpURLConnection) new URI(endpoint).toURL().openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(3500);
                conn.setReadTimeout(5500);
                conn.setRequestProperty("User-Agent", "TravelSphere-Discovery/2.0");

                if (conn.getResponseCode() == 200) {
                    JsonNode root = objectMapper.readTree(conn.getInputStream());
                    return parseOverpassElements(root, lat, lon);
                }
            } catch (Exception ex) {
                log.debug("Overpass mirror {} failed: {}", base, ex.getMessage());
            }
        }
        return Collections.emptyList();
    }

    protected List<Place> parseOverpassElements(JsonNode root, double userLat, double userLon) {
        JsonNode elements = root.path("elements");
        List<Place> results = new ArrayList<>();
        Set<String> seenNames = new HashSet<>();

        if (elements.isArray()) {
            for (JsonNode el : elements) {
                JsonNode tags = el.path("tags");
                String name = firstNonBlank(
                        tags.path("name:en").asText(""),
                        tags.path("name").asText("")
                );
                if (name == null || name.isBlank()) continue;

                String normalized = name.toLowerCase(Locale.ROOT).trim();
                if (!seenNames.add(normalized)) continue;

                double pLat = el.has("lat") ? el.path("lat").asDouble() : el.path("center").path("lat").asDouble(0.0);
                double pLon = el.has("lon") ? el.path("lon").asDouble() : el.path("center").path("lon").asDouble(0.0);
                if (pLat == 0.0 && pLon == 0.0) continue;

                String id = "cloud-" + el.path("type").asText("node") + "-" + el.path("id").asText(UUID.randomUUID().toString());
                String category = categorizeTag(tags);
                String desc = firstNonBlank(
                        tags.path("description").asText(""),
                        tags.path("wikipedia").asText("").isBlank() ? "" : "Notable local landmark (" + tags.path("wikipedia").asText() + ").",
                        buildDescription(tags, name, category)
                );
                String location = firstNonBlank(
                        tags.path("addr:city").asText(""),
                        tags.path("addr:suburb").asText(""),
                        tags.path("addr:district").asText(""),
                        tags.path("addr:state").asText(""),
                        "Local Hidden Gem"
                );

                String defaultImg = getCategoryFallbackImage(category);
                Place place = new Place(id, name, category, desc, location, defaultImg, pLat, pLon, 4.7);
                results.add(place.withDistance(userLat, userLon));
            }
        }
        results.sort(Comparator.comparingDouble(p -> p.distanceKm() != null ? p.distanceKm() : Double.MAX_VALUE));
        return results;
    }

    private List<Place> queryNominatimPoi(double lat, double lon) throws Exception {
        String urlStr = String.format(Locale.US,
                "https://nominatim.openstreetmap.org/reverse?format=json&lat=%f&lon=%f&extratags=1",
                lat, lon
        );
        HttpURLConnection conn = (HttpURLConnection) new URI(urlStr).toURL().openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(3000);
        conn.setReadTimeout(4000);
        conn.setRequestProperty("User-Agent", "TravelSphere-App/2.0");

        if (conn.getResponseCode() != 200) {
            return Collections.emptyList();
        }

        JsonNode root = objectMapper.readTree(conn.getInputStream());
        String displayName = root.path("display_name").asText("");
        if (displayName.isBlank()) return Collections.emptyList();

        String id = "cloud-loc-" + Math.abs(displayName.hashCode());
        String name = root.path("name").asText("");
        if (name.isBlank()) {
            name = displayName.split(",")[0].trim();
        }
        String category = "Forts & Heritage";
        String desc = "Cloud discovered local area: " + displayName;
        String location = firstNonBlank(
                root.path("address").path("city").asText(""),
                root.path("address").path("town").asText(""),
                root.path("address").path("state").asText(""),
                "Scenic Area"
        );

        Place p = new Place(id, name, category, desc, location, getCategoryFallbackImage(category), lat, lon, 4.6);
        return List.of(p.withDistance(lat, lon));
    }

    private String categorizeTag(JsonNode tags) {
        if (tags.has("amenity") && "place_of_worship".equalsIgnoreCase(tags.path("amenity").asText())) {
            return "Temples";
        }
        if (tags.has("historic")) {
            String h = tags.path("historic").asText().toLowerCase(Locale.ROOT);
            if (h.contains("monument") || h.contains("memorial")) return "Monument";
            return "Forts & Heritage";
        }
        if (tags.has("natural")) {
            String n = tags.path("natural").asText().toLowerCase(Locale.ROOT);
            if (n.contains("waterfall")) return "Waterfalls";
            if (n.contains("peak") || n.contains("cliff")) return "Mountains";
            if (n.contains("beach")) return "Beaches";
            if (n.contains("water") || n.contains("spring")) return "Lakes & Rivers";
            return "Adventure";
        }
        if (tags.has("leisure")) {
            String l = tags.path("leisure").asText().toLowerCase(Locale.ROOT);
            if (l.contains("nature_reserve")) return "Wildlife";
            return "Lakes & Rivers";
        }
        if (tags.has("tourism")) {
            String t = tags.path("tourism").asText().toLowerCase(Locale.ROOT);
            if (t.contains("viewpoint")) return "Mountains";
            if (t.contains("museum") || t.contains("gallery")) return "Monument";
            if (t.contains("zoo")) return "Wildlife";
            if (t.contains("camp_site")) return "Adventure";
            return "Forts & Heritage";
        }
        return "Monument";
    }

    private String buildDescription(JsonNode tags, String name, String category) {
        StringBuilder sb = new StringBuilder();
        if (tags.has("historic")) sb.append("Historic ").append(tags.get("historic").asText().replace('_', ' ')).append(". ");
        else if (tags.has("natural")) sb.append("Natural ").append(tags.get("natural").asText().replace('_', ' ')).append(". ");
        else if (tags.has("tourism")) sb.append("Local ").append(tags.get("tourism").asText().replace('_', ' ')).append(". ");
        else if (tags.has("amenity")) sb.append("Sacred ").append(tags.path("religion").asText("local")).append(" heritage site. ");
        sb.append(name).append(" is a cloud-discovered ").append(category.toLowerCase(Locale.ROOT)).append(" spot worth visiting nearby.");
        return sb.toString();
    }

    private String getCategoryFallbackImage(String category) {
        return switch (category) {
            case "Waterfalls" -> "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?w=800";
            case "Forts & Heritage" -> "https://images.unsplash.com/photo-1599661046289-e31897846e41?w=800";
            case "Mountains" -> "https://images.unsplash.com/photo-1506744038136-46273834b3fb?w=800";
            case "Temples" -> "https://images.unsplash.com/photo-1548013146-72479768bada?w=800";
            case "Beaches" -> "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800";
            case "Wildlife" -> "https://images.unsplash.com/photo-1534177616072-ef7dc120449d?w=800";
            case "Lakes & Rivers" -> "https://images.unsplash.com/photo-1501785888041-af3ef285b470?w=800";
            default -> "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=800";
        };
    }

    private String firstNonBlank(String... values) {
        for (String v : values) {
            if (v != null && !v.isBlank()) {
                return v.trim();
            }
        }
        return "";
    }

    public int getCachedEntriesCount() {
        return cloudCache.size();
    }

    public long getCacheHits() {
        return cacheHits.get();
    }

    public long getCacheMisses() {
        return cacheMisses.get();
    }

    public boolean isRegionCached(double lat, double lon, double radiusKm) {
        String key = getCacheKey(lat, lon, radiusKm);
        CachedEntry entry = cloudCache.get(key);
        return entry != null && !entry.isExpired(System.currentTimeMillis());
    }

    public void seedCacheForTesting(double lat, double lon, double radiusKm, List<Place> places) {
        String key = getCacheKey(lat, lon, radiusKm);
        cloudCache.put(key, new CachedEntry(Collections.unmodifiableList(places), System.currentTimeMillis() + CACHE_TTL.toMillis()));
    }

    public void clearCache() {
        cloudCache.clear();
        geoNameCache.clear();
        cacheHits.set(0);
        cacheMisses.set(0);
    }
}
