package com.travelsphere.places.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlaceDto {

    private UUID id;
    private String name;
    private String description;

    // Category
    private Long categoryId;
    private String categoryName;
    private String categorySlug;
    private String categoryIcon;

    // Location
    private Double latitude;
    private Double longitude;
    private String address;
    private String city;
    private String state;
    private String country;

    // Contact
    private String phone;
    private String website;
    private String email;

    // Hours
    private String openingHours;

    // Ratings
    private Double rating;
    private Integer ratingCount;

    // Provider / attribution
    private String sourceProvider;
    private String attributionText;

    // Status flags
    private boolean active;
    private boolean featured;
    private boolean verified;

    // Images
    private List<PlaceImageDto> images;
    private String primaryImageUrl;

    // Computed — distance from user's search origin in km
    private Double distanceKm;

    // Audit
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class PlaceImageDto {
        private UUID id;
        private String imageUrl;
        private String caption;
        private boolean isPrimary;
        private int sortOrder;
    }
}
