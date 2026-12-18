package com.travelsphere.places;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Endpoints for live GPS reverse-geocoding, IP-geolocation fallback, and cloud cache metrics.
 */
@RestController
@RequestMapping("/api/v1/places")
public class LocationResolveController {

    private final IpGeolocationService ipGeolocationService;
    private final CloudPlaceService cloudPlaceService;

    public LocationResolveController(IpGeolocationService ipGeolocationService,
                                     CloudPlaceService cloudPlaceService) {
        this.ipGeolocationService = ipGeolocationService;
        this.cloudPlaceService = cloudPlaceService;
    }

    @GetMapping("/resolve-location")
    public ResponseEntity<?> resolveLocation(HttpServletRequest request,
                                             @RequestParam(defaultValue = "25") double radius) {
        String clientIp = extractClientIp(request);
        IpGeolocationService.IpGeolocationResult geo = ipGeolocationService.lookup(clientIp);
        if (geo == null) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(Map.of(
                            "success", false,
                            "message", "Unable to determine location automatically via IP. Please allow browser GPS or select a city."
                    ));
        }
        // Warm cloud cache for derived coordinates (best-effort)
        try {
            cloudPlaceService.fetchDeepPlacesFromCloud(geo.lat(), geo.lon(), radius);
        } catch (Exception ignored) {}
        return ResponseEntity.ok(new LocationDto(geo.lat(), geo.lon(), geo.city(), geo.source()));
    }

    @GetMapping("/reverse-geocode")
    public ResponseEntity<LocationDto> reverseGeocode(
            @RequestParam double lat,
            @RequestParam double lon) {
        String areaName = cloudPlaceService.reverseGeocode(lat, lon);
        return ResponseEntity.ok(new LocationDto(lat, lon, areaName, "gps-nominatim-cache"));
    }

    @GetMapping("/geocode")
    public ResponseEntity<?> geocode(@RequestParam String q) {
        return cloudPlaceService.geocodeArea(q)
                .<ResponseEntity<?>>map(coords -> ResponseEntity.ok(
                        new LocationDto(coords[0], coords[1], q.trim(), "osm-nominatim")))
                .orElseGet(() -> ResponseEntity.badRequest()
                        .body(Map.of("success", false, "message", "Location not found: " + q)));
    }

    @GetMapping("/cache-stats")
    public ResponseEntity<Map<String, Object>> cacheStats() {
        return ResponseEntity.ok(Map.of(
                "cachedRegions", cloudPlaceService.getCachedEntriesCount(),
                "cacheHits", cloudPlaceService.getCacheHits(),
                "cacheMisses", cloudPlaceService.getCacheMisses(),
                "curatedPlacesCount", PlaceCatalog.all().size()
        ));
    }

    private String extractClientIp(HttpServletRequest request) {
        String xfHeader = request.getHeader("X-Forwarded-For");
        if (xfHeader != null && !xfHeader.isBlank()) {
            return xfHeader.split(",")[0].trim();
        }
        String realIp = request.getHeader("X-Real-IP");
        if (realIp != null && !realIp.isBlank()) {
            return realIp.trim();
        }
        return request.getRemoteAddr();
    }

    public record LocationDto(double latitude, double longitude, String city, String source) {}
}
