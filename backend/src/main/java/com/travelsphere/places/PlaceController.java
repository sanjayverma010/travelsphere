package com.travelsphere.places;

import com.travelsphere.common.ApiResponse;
import com.travelsphere.common.PagedResponse;
import com.travelsphere.places.dto.NearbySearchRequest;
import com.travelsphere.places.dto.PlaceDto;
import com.travelsphere.places.dto.PlaceSummaryDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/places")
@Slf4j
@RequiredArgsConstructor
public class PlaceController {

    private final PlaceService placeService;

    /**
     * GET /api/v1/places/nearby?lat=&lon=&radius=&category=&page=&size=
     */
    @GetMapping("/nearby")
    public ResponseEntity<ApiResponse<PagedResponse<PlaceSummaryDto>>> findNearby(
            @Valid @ModelAttribute NearbySearchRequest request) {

        log.debug("Nearby search: lat={}, lon={}, radiusKm={}, category={}",
                request.getLat(), request.getLon(), request.getRadiusKm(), request.getCategory());

        Page<PlaceSummaryDto> page = placeService.findNearby(request);
        return ResponseEntity.ok(ApiResponse.success(PagedResponse.of(page)));
    }

    /**
     * GET /api/v1/places/search?q=&lat=&lon=&radius=&page=&size=
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PagedResponse<PlaceSummaryDto>>> search(
            @RequestParam String q,
            @RequestParam(required = false) Double lat,
            @RequestParam(required = false) Double lon,
            @RequestParam(required = false, defaultValue = "50") Double radius,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        log.debug("Text search: q={}, lat={}, lon={}, radiusKm={}", q, lat, lon, radius);
        Page<PlaceSummaryDto> result = placeService.search(q, lat, lon, radius, page, size);
        return ResponseEntity.ok(ApiResponse.success(PagedResponse.of(result)));
    }

    /**
     * GET /api/v1/places/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PlaceDto>> getById(
            @PathVariable UUID id,
            @RequestParam(required = false) Double lat,
            @RequestParam(required = false) Double lon) {

        return placeService.getById(id, lat, lon)
                .map(dto -> ResponseEntity.ok(ApiResponse.success(dto)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
