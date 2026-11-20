package com.travelsphere.places;

import com.travelsphere.categories.PlaceCategory;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import org.locationtech.jts.geom.Point;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "places", indexes = {
    @Index(name = "idx_places_category", columnList = "category_id"),
    @Index(name = "idx_places_active", columnList = "active"),
    @Index(name = "idx_places_external_id", columnList = "source_provider, external_id"),
    @Index(name = "idx_places_city_country", columnList = "city, country"),
    @Index(name = "idx_places_featured", columnList = "featured")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Place {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private PlaceCategory category;

    @Column
    private Double latitude;

    @Column
    private Double longitude;

    /**
     * PostGIS POINT geometry (SRID 4326).
     * Stored as geography(POINT,4326) in PostgreSQL.
     * Used for ST_DWithin spatial queries.
     */
    @Column(columnDefinition = "geography(POINT,4326)")
    @JdbcTypeCode(SqlTypes.GEOMETRY)
    private Point location;

    @Column(length = 500)
    private String address;

    @Column(length = 100)
    private String city;

    @Column(length = 100)
    private String state;

    @Column(length = 100)
    private String country;

    @Column(length = 30)
    private String phone;

    @Column(length = 255)
    private String website;

    @Column(length = 255)
    private String email;

    /** JSON text storing structured opening hours */
    @Column(columnDefinition = "TEXT")
    private String openingHours;

    @Column
    private Double rating;

    @Column
    private Integer ratingCount;

    /** Source provider: "geoapify", "admin", "osm", etc. */
    @Column(length = 50)
    private String sourceProvider;

    /** Provider's own ID for deduplication */
    @Column(length = 255)
    private String externalId;

    @Column(columnDefinition = "TEXT")
    private String attributionText;

    @Column(nullable = false)
    @Builder.Default
    private boolean active = true;

    @Column(nullable = false)
    @Builder.Default
    private boolean featured = false;

    @Column(nullable = false)
    @Builder.Default
    private boolean verified = false;

    /** Soft delete timestamp — null means not deleted */
    @Column
    private LocalDateTime deletedAt;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "place", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<PlaceImage> images = new ArrayList<>();

    // ---- Helpers ----

    public boolean isDeleted() {
        return deletedAt != null;
    }
}
