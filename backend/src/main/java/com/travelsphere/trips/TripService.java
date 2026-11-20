package com.travelsphere.trips;

import com.travelsphere.common.exception.ForbiddenException;
import com.travelsphere.common.exception.ResourceNotFoundException;
import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceRepository;
import com.travelsphere.trips.dto.AddStopRequest;
import com.travelsphere.trips.dto.CreateTripRequest;
import com.travelsphere.user.User;
import com.travelsphere.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class TripService {

    private static final double EARTH_RADIUS_KM = 6371.0;

    private final TripRepository tripRepository;
    private final TripStopRepository tripStopRepository;
    private final UserRepository userRepository;
    private final PlaceRepository placeRepository;

    // ── CRUD ──────────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public Page<Trip> listTrips(UUID userId, Pageable pageable) {
        User user = findUser(userId);
        return tripRepository.findByUserOrderByCreatedAtDesc(user, pageable);
    }

    @Transactional(readOnly = true)
    public Trip getTrip(UUID tripId, UUID userId) {
        User user = findUser(userId);
        return tripRepository.findByIdAndUser(tripId, user)
                .orElseThrow(() -> new ResourceNotFoundException("Trip", "id", tripId));
    }

    @Transactional
    public Trip createTrip(UUID userId, CreateTripRequest request) {
        User user = findUser(userId);
        Trip trip = Trip.builder()
                .user(user)
                .name(request.name())
                .description(request.description())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .isPublic(request.isPublic() != null ? request.isPublic() : false)
                .build();
        log.info("User {} created trip '{}'", userId, request.name());
        return tripRepository.save(trip);
    }

    @Transactional
    public Trip updateTrip(UUID tripId, UUID userId, CreateTripRequest request) {
        Trip trip = getTrip(tripId, userId);
        trip.setName(request.name());
        trip.setDescription(request.description());
        trip.setStartDate(request.startDate());
        trip.setEndDate(request.endDate());
        if (request.isPublic() != null) trip.setIsPublic(request.isPublic());
        log.info("User {} updated trip {}", userId, tripId);
        return tripRepository.save(trip);
    }

    @Transactional
    public void deleteTrip(UUID tripId, UUID userId) {
        Trip trip = getTrip(tripId, userId);
        trip.setDeletedAt(Instant.now());
        tripRepository.save(trip);
        log.info("User {} soft-deleted trip {}", userId, tripId);
    }

    // ── STOP MANAGEMENT ───────────────────────────────────────────────────────

    @Transactional
    public TripStop addStop(UUID tripId, UUID userId, AddStopRequest request) {
        Trip trip = getTrip(tripId, userId);
        Place place = findPlace(request.placeId());

        List<TripStop> existing = tripStopRepository.findByTripOrderByStopOrder(trip);
        int nextOrder = existing.size() + 1;

        TripStop stop = TripStop.builder()
                .trip(trip)
                .place(place)
                .stopOrder(nextOrder)
                .notes(request.notes())
                .visitDurationMinutes(request.visitDurationMinutes())
                .arrivalTime(request.arrivalTime())
                .build();

        TripStop saved = tripStopRepository.save(stop);
        recalculateDistance(trip);
        log.info("User {} added stop (place {}) to trip {}", userId, request.placeId(), tripId);
        return saved;
    }

    @Transactional
    public void removeStop(UUID tripId, Long stopId, UUID userId) {
        Trip trip = getTrip(tripId, userId);
        tripStopRepository.deleteByTripAndId(trip, stopId);
        // renumber stops
        List<TripStop> remaining = tripStopRepository.findByTripOrderByStopOrder(trip);
        for (int i = 0; i < remaining.size(); i++) {
            remaining.get(i).setStopOrder(i + 1);
        }
        tripStopRepository.saveAll(remaining);
        recalculateDistance(trip);
        log.info("User {} removed stop {} from trip {}", userId, stopId, tripId);
    }

    @Transactional
    public List<TripStop> reorderStops(UUID tripId, UUID userId, List<Long> orderedStopIds) {
        Trip trip = getTrip(tripId, userId);
        List<TripStop> stops = tripStopRepository.findByTripOrderByStopOrder(trip);

        // validate all IDs belong to this trip
        for (Long id : orderedStopIds) {
            boolean found = stops.stream().anyMatch(s -> s.getId().equals(id));
            if (!found) {
                throw new ResourceNotFoundException("TripStop", "id", id);
            }
        }

        for (int i = 0; i < orderedStopIds.size(); i++) {
            final int order = i + 1;
            final Long stopId = orderedStopIds.get(i);
            stops.stream()
                    .filter(s -> s.getId().equals(stopId))
                    .findFirst()
                    .ifPresent(s -> s.setStopOrder(order));
        }

        List<TripStop> saved = tripStopRepository.saveAll(stops);
        recalculateDistance(trip);
        log.info("User {} reordered stops of trip {}", userId, tripId);
        return saved.stream().sorted((a, b) -> a.getStopOrder() - b.getStopOrder()).toList();
    }

    // ── DISTANCE CALCULATION (Haversine sum) ──────────────────────────────────

    private void recalculateDistance(Trip trip) {
        List<TripStop> stops = tripStopRepository.findByTripOrderByStopOrder(trip);
        double totalKm = 0.0;
        int totalMinutes = 0;

        for (TripStop stop : stops) {
            if (stop.getVisitDurationMinutes() != null) {
                totalMinutes += stop.getVisitDurationMinutes();
            }
        }

        for (int i = 0; i < stops.size() - 1; i++) {
            Place a = stops.get(i).getPlace();
            Place b = stops.get(i + 1).getPlace();
            if (a.getLatitude() != null && a.getLongitude() != null
                    && b.getLatitude() != null && b.getLongitude() != null) {
                totalKm += haversineKm(
                        a.getLatitude().doubleValue(), a.getLongitude().doubleValue(),
                        b.getLatitude().doubleValue(), b.getLongitude().doubleValue());
            }
        }

        // estimate travel time: assume 40 km/h average
        int travelMinutes = (int) Math.round((totalKm / 40.0) * 60);

        trip.setTotalDistanceKm(BigDecimal.valueOf(totalKm).setScale(3, java.math.RoundingMode.HALF_UP));
        trip.setEstimatedDurationMinutes(totalMinutes + travelMinutes);
        tripRepository.save(trip);
    }

    /**
     * Haversine formula: returns distance in kilometres between two lat/lon points.
     */
    public static double haversineKm(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return EARTH_RADIUS_KM * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

    // ── helpers ───────────────────────────────────────────────────────────────

    private User findUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
    }

    private Place findPlace(UUID placeId) {
        return placeRepository.findById(placeId)
                .orElseThrow(() -> new ResourceNotFoundException("Place", "id", placeId));
    }
}
