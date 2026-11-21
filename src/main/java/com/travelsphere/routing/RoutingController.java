package com.travelsphere.routing;

import com.travelsphere.common.ApiResponse;
import com.travelsphere.routing.dto.RouteCalculationRequest;
import com.travelsphere.routing.dto.RouteResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/routes")
@Tag(name = "Routing & Navigation", description = "Endpoints for calculating routes, estimated travel time and alternatives")
public class RoutingController {

    private final RoutingService routingService;

    public RoutingController(RoutingService routingService) {
        this.routingService = routingService;
    }

    @PostMapping("/calculate")
    @Operation(summary = "Calculate travel distance, duration and turn-by-turn guidance")
    public ResponseEntity<ApiResponse<RouteResult>> calculateRoute(@Valid @RequestBody RouteCalculationRequest request) {
        RouteResult result = routingService.calculateRoute(request);
        return ResponseEntity.ok(ApiResponse.success("Route calculated successfully", result));
    }

    @PostMapping("/alternatives")
    @Operation(summary = "Get alternative travel routes for a destination")
    public ResponseEntity<ApiResponse<List<RouteResult>>> getAlternatives(@Valid @RequestBody RouteCalculationRequest request) {
        List<RouteResult> results = routingService.getAlternatives(request);
        return ResponseEntity.ok(ApiResponse.success("Alternative routes calculated", results));
    }
}
