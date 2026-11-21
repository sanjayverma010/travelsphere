package com.travelsphere.routing;

import com.travelsphere.common.BadRequestException;
import com.travelsphere.places.Place;
import com.travelsphere.routing.dto.RouteCalculationRequest;
import com.travelsphere.routing.dto.RouteResult;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class RoutingService {

    public RouteResult calculateRoute(RouteCalculationRequest request) {
        validateCoordinates(request.getOriginLat(), request.getOriginLon());
        validateCoordinates(request.getDestLat(), request.getDestLon());

        double straightLineKm = Place.calculateDistanceKm(
                request.getOriginLat(), request.getOriginLon(),
                request.getDestLat(), request.getDestLon()
        );

        // Road distance multiplier (~1.25x - 1.35x for realistic road network)
        double roadDistanceKm = Math.round((straightLineKm * 1.3) * 10.0) / 10.0;
        String mode = request.getMode() != null ? request.getMode().toUpperCase() : "DRIVING";

        // Speed in km/h by mode
        double speedKmh = switch (mode) {
            case "WALKING" -> 4.8;
            case "CYCLING" -> 16.0;
            default -> 48.0;
        };

        int durationMinutes = Math.max(1, (int) Math.round((roadDistanceKm / speedKmh) * 60));

        String navUrl = String.format(Locale.US,
                "https://www.google.com/maps/dir/?api=1&origin=%f,%f&destination=%f,%f&travelmode=%s",
                request.getOriginLat(), request.getOriginLon(),
                request.getDestLat(), request.getDestLon(),
                mode.toLowerCase()
        );

        List<String> steps = new ArrayList<>();
        steps.add(String.format("Depart from origin (%.4f, %.4f)", request.getOriginLat(), request.getOriginLon()));
        steps.add(String.format("Follow primary route via nearest arterial road (%s)", mode));
        if (roadDistanceKm > 5.0) {
            steps.add(String.format("Continue on highway / main connector for %.1f km", roadDistanceKm * 0.7));
        }
        steps.add("Turn toward destination access road");
        steps.add(String.format("Arrive at destination (%.4f, %.4f)", request.getDestLat(), request.getDestLon()));

        return new RouteResult(
                UUID.randomUUID().toString(),
                roadDistanceKm,
                durationMinutes,
                mode,
                String.format("Optimal %s route (%.1f km, approx %d min)", mode.toLowerCase(), roadDistanceKm, durationMinutes),
                navUrl,
                steps
        );
    }

    public List<RouteResult> getAlternatives(RouteCalculationRequest request) {
        RouteResult primary = calculateRoute(request);

        // Alternative 1: Scenic / Secondary route (slightly longer, different duration)
        double alt1Dist = Math.round((primary.getDistanceKm() * 1.15) * 10.0) / 10.0;
        int alt1Dur = (int) Math.round(primary.getEstimatedMinutes() * 1.2);
        RouteResult alt1 = new RouteResult(
                UUID.randomUUID().toString(),
                alt1Dist,
                alt1Dur,
                primary.getTravelMode(),
                "Alternative Scenic Route via scenic countryside",
                primary.getNavigationUrl(),
                primary.getSteps()
        );

        return List.of(primary, alt1);
    }

    private void validateCoordinates(Double lat, Double lon) {
        if (lat == null || lon == null) {
            throw new BadRequestException("Latitude and longitude must not be null");
        }
        if (lat < -90.0 || lat > 90.0) {
            throw new BadRequestException("Latitude must be between -90 and 90 degrees");
        }
        if (lon < -180.0 || lon > 180.0) {
            throw new BadRequestException("Longitude must be between -180 and 180 degrees");
        }
    }
}
