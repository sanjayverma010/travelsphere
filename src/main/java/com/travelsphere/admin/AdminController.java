package com.travelsphere.admin;

import com.travelsphere.admin.dto.CreatePlaceRequest;
import com.travelsphere.admin.dto.DashboardStatsDto;
import com.travelsphere.admin.dto.UpdatePlaceRequest;
import com.travelsphere.common.ApiResponse;
import com.travelsphere.places.Place;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
@Tag(name = "Admin Operations", description = "Endpoints for administrative monitoring and managing curated places")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    @Operation(summary = "Get admin system dashboard statistics and counts")
    public ResponseEntity<ApiResponse<DashboardStatsDto>> getDashboardStats() {
        DashboardStatsDto stats = adminService.getDashboardStats();
        return ResponseEntity.ok(ApiResponse.success("Dashboard metrics retrieved", stats));
    }

    @PostMapping("/places")
    @Operation(summary = "Create a new curated tourist destination")
    public ResponseEntity<ApiResponse<Place>> createPlace(@Valid @RequestBody CreatePlaceRequest request) {
        Place created = adminService.createPlace(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Place created successfully", created));
    }

    @PutMapping("/places/{id}")
    @Operation(summary = "Update an existing curated tourist destination")
    public ResponseEntity<ApiResponse<Place>> updatePlace(
            @PathVariable String id,
            @Valid @RequestBody UpdatePlaceRequest request) {
        Place updated = adminService.updatePlace(id, request);
        return ResponseEntity.ok(ApiResponse.success("Place updated successfully", updated));
    }

    @DeleteMapping("/places/{id}")
    @Operation(summary = "Delete or deactivate a curated tourist destination")
    public ResponseEntity<ApiResponse<Void>> deletePlace(@PathVariable String id) {
        adminService.deletePlace(id);
        return ResponseEntity.ok(ApiResponse.success("Place deleted successfully", null));
    }
}
