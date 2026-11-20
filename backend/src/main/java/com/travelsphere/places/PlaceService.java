package com.travelsphere.places;

import com.travelsphere.categories.PlaceCategory;
import com.travelsphere.categories.PlaceCategoryService;
import com.travelsphere.location.LocationService;
import com.travelsphere.places.dto.NearbySearchRequest;
import com.travelsphere.places.dto.PlaceDto;
import com.travelsphere.places.dto.PlaceSummaryDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlaceService {

    private final PlaceRepository placeRepository;
    private final PlaceCategoryService categoryService;
    private final LocationService locationService;
    private final PlaceMapper placeMapper;

    // ---- Nearby search ----

    public Page<PlaceSummaryDto> findNearby(NearbySearchRequest request) {
        locationService.validateCoordinates(request.getLat(), request.getLon());
        double radiusMeters = request.getRadiusKm() * 1000.0;
        PageRequest pageable = PageRequest.of(request.getPage(), request.getSize());

        Page<Place> places;
        if (request.getCategory() != null && !request.getCategory().isBlank()) {
            places = placeRepository.findNearbyByCategory(
                    request.getLat(), request.getLon(), radiusMeters, request.getCategory(), pageable);
        } else {
            places = placeRepository.findNearby(request.getLat(), request.getLon(), radiusMeters, pageable);
        }

        return places.map(place -> toSummaryDto(place, request.getLat(), request.getLon()));
    }

    // ---- Text search ----

    public Page<PlaceSummaryDto> search(String query, Double lat, Double lon, Double radiusKm, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        Page<Place> places;
        if (lat != null && lon != null) {
            locationService.validateCoordinates(lat, lon);
            double radiusMeters = (radiusKm != null ? radiusKm : 50.0) * 1000.0;
            places = placeRepository.searchByTextWithinRadius(query, lat, lon, radiusMeters, pageable);
        } else {
            places = placeRepository.searchByNameOrDescription(query, pageable);
        }
        return places.map(place -> toSummaryDto(place, lat, lon));
    }

    // ---- Get by ID ----

    public Optional<PlaceDto> getById(UUID id, Double lat, Double lon) {
        return placeRepository.findByIdAndDeletedAtIsNull(id)
                .map(place -> placeMapper.toDto(place, computeDistance(place, lat, lon)));
    }

    // ---- CRUD ----

    @Transactional
    public PlaceDto create(Place place) {
        log.info("Creating place: {}", place.getName());
        Place saved = placeRepository.save(place);
        return placeMapper.toDto(saved, null);
    }

    @Transactional
    public Optional<PlaceDto> update(UUID id, Place updated) {
        return placeRepository.findByIdAndDeletedAtIsNull(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setDescription(updated.getDescription());
            existing.setAddress(updated.getAddress());
            existing.setCity(updated.getCity());
            existing.setState(updated.getState());
            existing.setCountry(updated.getCountry());
            existing.setPhone(updated.getPhone());
            existing.setWebsite(updated.getWebsite());
            existing.setEmail(updated.getEmail());
            existing.setOpeningHours(updated.getOpeningHours());
            existing.setLatitude(updated.getLatitude());
            existing.setLongitude(updated.getLongitude());
            existing.setLocation(updated.getLocation());
            existing.setActive(updated.isActive());
            existing.setFeatured(updated.isFeatured());
            existing.setVerified(updated.isVerified());
            if (updated.getCategory() != null) {
                existing.setCategory(updated.getCategory());
            }
            log.info("Updated place id={}", id);
            return placeMapper.toDto(placeRepository.save(existing), null);
        });
    }

    @Transactional
    public boolean softDelete(UUID id) {
        return placeRepository.findByIdAndDeletedAtIsNull(id).map(place -> {
            place.setDeletedAt(LocalDateTime.now());
            place.setActive(false);
            placeRepository.save(place);
            log.info("Soft-deleted place id={}", id);
            return true;
        }).orElse(false);
    }

    // ---- Helpers ----

    private PlaceSummaryDto toSummaryDto(Place place, Double lat, Double lon) {
        Double distance = computeDistance(place, lat, lon);
        return placeMapper.toSummaryDto(place, distance);
    }

    private Double computeDistance(Place place, Double lat, Double lon) {
        if (lat == null || lon == null || place.getLatitude() == null || place.getLongitude() == null) {
            return null;
        }
        double meters = locationService.calculateDistanceMeters(lat, lon, place.getLatitude(), place.getLongitude());
        return meters / 1000.0; // return as km
    }
}
