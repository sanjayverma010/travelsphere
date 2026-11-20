package com.travelsphere.places.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlaceSummaryDto {

    private UUID id;
    private String name;
    private String city;
    private String country;
    private Double latitude;
    private Double longitude;

    /** Category */
    private Long categoryId;
    private String categoryName;
    private String categorySlug;
    private String categoryIcon;

    /** Primary image thumbnail */
    private String primaryImageUrl;

    /** Aggregate rating */
    private Double rating;
    private Integer ratingCount;

    /** Status */
    private boolean featured;
    private boolean verified;

    /** Distance from search origin in km (null if no location provided) */
    private Double distanceKm;
}
