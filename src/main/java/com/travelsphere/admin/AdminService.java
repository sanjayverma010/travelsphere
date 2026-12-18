package com.travelsphere.admin;

import com.travelsphere.admin.dto.CreatePlaceRequest;
import com.travelsphere.admin.dto.DashboardStatsDto;
import com.travelsphere.admin.dto.UpdatePlaceRequest;
import com.travelsphere.auth.AuthService;
import com.travelsphere.common.BadRequestException;
import com.travelsphere.common.ResourceNotFoundException;
import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceCatalog;
import com.travelsphere.reviews.ReviewService;
import com.travelsphere.trips.TripService;
import org.springframework.stereotype.Service;

import java.lang.management.ManagementFactory;

@Service
public class AdminService {

    private final AuthService authService;
    private final TripService tripService;
    private final ReviewService reviewService;

    public AdminService(AuthService authService, TripService tripService, ReviewService reviewService) {
        this.authService = authService;
        this.tripService = tripService;
        this.reviewService = reviewService;
    }

    public DashboardStatsDto getDashboardStats() {
        long uptimeSeconds = ManagementFactory.getRuntimeMXBean().getUptime() / 1000;
        return new DashboardStatsDto(
                PlaceCatalog.all().size(),
                authService.getTotalUsersCount(),
                tripService.getTotalTripsCount(),
                reviewService.getTotalReviewsCount(),
                "HEALTHY (All services UP)",
                uptimeSeconds
        );
    }

    public Place createPlace(CreatePlaceRequest request) {
        boolean exists = PlaceCatalog.all().stream()
                .anyMatch(p -> p.id().equalsIgnoreCase(request.getId()));
        if (exists) {
            throw new BadRequestException("Place with ID " + request.getId() + " already exists");
        }

        Place place = new Place(
                request.getId(),
                request.getName(),
                request.getCategory(),
                request.getDescription(),
                request.getLocation(),
                request.getImage() != null ? request.getImage() : "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                request.getLatitude(),
                request.getLongitude(),
                request.getRating()
        );

        return PlaceCatalog.addPlace(place);
    }

    public Place updatePlace(String id, UpdatePlaceRequest request) {
        Place existing = PlaceCatalog.all().stream()
                .filter(p -> p.id().equalsIgnoreCase(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Place with ID " + id + " not found"));

        Place updated = new Place(
                id,
                request.getName(),
                request.getCategory(),
                request.getDescription(),
                request.getLocation(),
                request.getImage() != null ? request.getImage() : existing.image(),
                request.getLatitude(),
                request.getLongitude(),
                request.getRating() != null ? request.getRating() : existing.rating()
        );

        return PlaceCatalog.updatePlace(id, updated);
    }

    public void deletePlace(String id) {
        boolean removed = PlaceCatalog.deletePlace(id);
        if (!removed) {
            throw new ResourceNotFoundException("Place with ID " + id + " not found");
        }
    }
}
