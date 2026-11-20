package com.travelsphere.places.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NearbySearchRequest {

    @NotNull(message = "Latitude is required")
    @DecimalMin(value = "-90.0", message = "Latitude must be >= -90")
    @DecimalMax(value = "90.0", message = "Latitude must be <= 90")
    private Double lat;

    @NotNull(message = "Longitude is required")
    @DecimalMin(value = "-180.0", message = "Longitude must be >= -180")
    @DecimalMax(value = "180.0", message = "Longitude must be <= 180")
    private Double lon;

    @DecimalMin(value = "0.1", message = "Radius must be at least 0.1 km")
    @DecimalMax(value = "200.0", message = "Radius must be at most 200 km")
    @Builder.Default
    private Double radiusKm = 10.0;

    /** Optional: filter by category slug */
    private String category;

    @Min(value = 0)
    @Builder.Default
    private int page = 0;

    @Min(value = 1)
    @Max(value = 100)
    @Builder.Default
    private int size = 20;
}
