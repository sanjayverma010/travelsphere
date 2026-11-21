package com.travelsphere.trips;

import com.travelsphere.common.BadRequestException;
import com.travelsphere.common.ResourceNotFoundException;
import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceCatalog;
import com.travelsphere.trips.dto.CreateTripRequest;
import com.travelsphere.trips.dto.TripDto;
import com.travelsphere.trips.dto.TripStopDto;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TripService {

    private final Map<String, TripDto> tripDatabase = new ConcurrentHashMap<>();

    public TripService() {
        // Seed a sample golden triangle trip
        List<String> places = List.of("red-fort", "taj-mahal", "hawa-mahal");
        createTrip("tourist@travelsphere.com", new CreateTripRequest(
                "Golden Triangle Journey",
                "Classic 3-city tour covering Delhi, Agra and Jaipur",
                "2026-12-01",
                "2026-12-05",
                places
        ));
    }

    public TripDto createTrip(String userEmail, CreateTripRequest request) {
        String tripId = UUID.randomUUID().toString();
        List<TripStopDto> stops = new ArrayList<>();
        double totalDistance = 0.0;
        int totalMinutes = 0;

        if (request.getPlaceIds() != null && !request.getPlaceIds().isEmpty()) {
            Place prev = null;
            int order = 1;
            for (String pid : request.getPlaceIds()) {
                Place place = PlaceCatalog.all().stream()
                        .filter(p -> p.id().equalsIgnoreCase(pid))
                        .findFirst()
                        .orElse(null);

                if (place != null) {
                    stops.add(new TripStopDto(UUID.randomUUID().toString(), place, order++, "Stop notes for " + place.name(), 90));
                    if (prev != null) {
                        double leg = Place.calculateDistanceKm(prev.latitude(), prev.longitude(), place.latitude(), place.longitude());
                        totalDistance += leg;
                        totalMinutes += (int) (leg * 1.5); // avg speed + buffer
                    }
                    totalMinutes += 90; // visit duration
                    prev = place;
                }
            }
        }

        TripDto trip = new TripDto(
                tripId,
                userEmail.toLowerCase(),
                request.getName(),
                request.getDescription(),
                request.getStartDate(),
                request.getEndDate(),
                Math.round(totalDistance * 10.0) / 10.0,
                totalMinutes,
                stops,
                Instant.now()
        );

        tripDatabase.put(tripId, trip);
        return trip;
    }

    public List<TripDto> getUserTrips(String userEmail) {
        return tripDatabase.values().stream()
                .filter(t -> t.getUserEmail().equalsIgnoreCase(userEmail))
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .toList();
    }

    public TripDto getTripById(String tripId, String userEmail) {
        TripDto trip = tripDatabase.get(tripId);
        if (trip == null) {
            throw new ResourceNotFoundException("Trip with ID " + tripId + " not found");
        }
        return trip;
    }

    public TripDto updateTrip(String tripId, String userEmail, CreateTripRequest request) {
        TripDto trip = getTripById(tripId, userEmail);
        trip.setName(request.getName());
        if (request.getDescription() != null) trip.setDescription(request.getDescription());
        if (request.getStartDate() != null) trip.setStartDate(request.getStartDate());
        if (request.getEndDate() != null) trip.setEndDate(request.getEndDate());
        return trip;
    }

    public void deleteTrip(String tripId, String userEmail) {
        getTripById(tripId, userEmail);
        tripDatabase.remove(tripId);
    }

    public int getTotalTripsCount() {
        return tripDatabase.size();
    }
}
