package com.travelsphere.trips;

import com.travelsphere.auth.JwtTokenProvider;
import com.travelsphere.common.ApiResponse;
import com.travelsphere.trips.dto.CreateTripRequest;
import com.travelsphere.trips.dto.TripDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trips")
@Tag(name = "Trip Planner", description = "Endpoints for creating and managing custom tourism itineraries and trip stops")
public class TripController {

    private final TripService tripService;
    private final JwtTokenProvider jwtTokenProvider;

    public TripController(TripService tripService, JwtTokenProvider jwtTokenProvider) {
        this.tripService = tripService;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    private String getEmailFromHeader(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7).trim();
            if (jwtTokenProvider.validateToken(token)) {
                return jwtTokenProvider.getEmailFromToken(token);
            }
        }
        return "tourist@travelsphere.com"; // Guest / demo user fallback
    }

    @GetMapping
    @Operation(summary = "List all trips created by current user")
    public ResponseEntity<ApiResponse<List<TripDto>>> getTrips(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        String email = getEmailFromHeader(authHeader);
        List<TripDto> trips = tripService.getUserTrips(email);
        return ResponseEntity.ok(ApiResponse.success("Trips retrieved", trips));
    }

    @PostMapping
    @Operation(summary = "Create a new customized trip itinerary")
    public ResponseEntity<ApiResponse<TripDto>> createTrip(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @Valid @RequestBody CreateTripRequest request) {
        String email = getEmailFromHeader(authHeader);
        TripDto trip = tripService.createTrip(email, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Trip created successfully", trip));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get full details of a specific trip by ID")
    public ResponseEntity<ApiResponse<TripDto>> getTrip(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @PathVariable String id) {
        String email = getEmailFromHeader(authHeader);
        TripDto trip = tripService.getTripById(id, email);
        return ResponseEntity.ok(ApiResponse.success("Trip details retrieved", trip));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing trip")
    public ResponseEntity<ApiResponse<TripDto>> updateTrip(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @PathVariable String id,
            @Valid @RequestBody CreateTripRequest request) {
        String email = getEmailFromHeader(authHeader);
        TripDto updated = tripService.updateTrip(id, email, request);
        return ResponseEntity.ok(ApiResponse.success("Trip updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a trip by ID")
    public ResponseEntity<ApiResponse<Void>> deleteTrip(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @PathVariable String id) {
        String email = getEmailFromHeader(authHeader);
        tripService.deleteTrip(id, email);
        return ResponseEntity.ok(ApiResponse.success("Trip deleted successfully", null));
    }
}
