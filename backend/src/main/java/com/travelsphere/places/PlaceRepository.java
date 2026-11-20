package com.travelsphere.places;

import com.travelsphere.categories.PlaceCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlaceRepository extends JpaRepository<Place, UUID> {

    /**
     * PostGIS spatial query: finds places within radiusMeters of (lat, lon).
     * Uses ST_DWithin on geography columns (meters).
     */
    @Query(value = """
            SELECT p.* FROM places p
            WHERE p.deleted_at IS NULL
              AND p.active = true
              AND ST_DWithin(
                    p.location::geography,
                    ST_MakePoint(:lon, :lat)::geography,
                    :radiusMeters
                  )
            ORDER BY ST_Distance(
                    p.location::geography,
                    ST_MakePoint(:lon, :lat)::geography
                  ) ASC
            """,
            countQuery = """
            SELECT COUNT(*) FROM places p
            WHERE p.deleted_at IS NULL
              AND p.active = true
              AND ST_DWithin(
                    p.location::geography,
                    ST_MakePoint(:lon, :lat)::geography,
                    :radiusMeters
                  )
            """,
            nativeQuery = true)
    Page<Place> findNearby(
            @Param("lat") Double lat,
            @Param("lon") Double lon,
            @Param("radiusMeters") Double radiusMeters,
            Pageable pageable);

    /**
     * PostGIS spatial query filtered by category slug.
     */
    @Query(value = """
            SELECT p.* FROM places p
            JOIN place_categories pc ON pc.id = p.category_id
            WHERE p.deleted_at IS NULL
              AND p.active = true
              AND pc.slug = :categorySlug
              AND ST_DWithin(
                    p.location::geography,
                    ST_MakePoint(:lon, :lat)::geography,
                    :radiusMeters
                  )
            ORDER BY ST_Distance(
                    p.location::geography,
                    ST_MakePoint(:lon, :lat)::geography
                  ) ASC
            """,
            countQuery = """
            SELECT COUNT(*) FROM places p
            JOIN place_categories pc ON pc.id = p.category_id
            WHERE p.deleted_at IS NULL
              AND p.active = true
              AND pc.slug = :categorySlug
              AND ST_DWithin(
                    p.location::geography,
                    ST_MakePoint(:lon, :lat)::geography,
                    :radiusMeters
                  )
            """,
            nativeQuery = true)
    Page<Place> findNearbyByCategory(
            @Param("lat") Double lat,
            @Param("lon") Double lon,
            @Param("radiusMeters") Double radiusMeters,
            @Param("categorySlug") String categorySlug,
            Pageable pageable);

    /**
     * Full-text search using ILIKE on name and description.
     */
    @Query("""
            SELECT p FROM Place p
            WHERE p.deletedAt IS NULL
              AND p.active = true
              AND (LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%'))
                   OR LOWER(p.description) LIKE LOWER(CONCAT('%', :query, '%')))
            """)
    Page<Place> searchByNameOrDescription(@Param("query") String query, Pageable pageable);

    /**
     * Full-text search with spatial bounding — searches by text then optionally filters to radius.
     */
    @Query(value = """
            SELECT p.* FROM places p
            WHERE p.deleted_at IS NULL
              AND p.active = true
              AND (p.name ILIKE '%' || :query || '%' OR p.description ILIKE '%' || :query || '%')
              AND ST_DWithin(
                    p.location::geography,
                    ST_MakePoint(:lon, :lat)::geography,
                    :radiusMeters
                  )
            ORDER BY ST_Distance(
                    p.location::geography,
                    ST_MakePoint(:lon, :lat)::geography
                  ) ASC
            """,
            countQuery = """
            SELECT COUNT(*) FROM places p
            WHERE p.deleted_at IS NULL
              AND p.active = true
              AND (p.name ILIKE '%' || :query || '%' OR p.description ILIKE '%' || :query || '%')
              AND ST_DWithin(
                    p.location::geography,
                    ST_MakePoint(:lon, :lat)::geography,
                    :radiusMeters
                  )
            """,
            nativeQuery = true)
    Page<Place> searchByTextWithinRadius(
            @Param("query") String query,
            @Param("lat") Double lat,
            @Param("lon") Double lon,
            @Param("radiusMeters") Double radiusMeters,
            Pageable pageable);

    Page<Place> findByCategoryAndActiveAndDeletedAtIsNull(PlaceCategory category, boolean active, Pageable pageable);

    Optional<Place> findBySourceProviderAndExternalId(String sourceProvider, String externalId);

    Optional<Place> findByIdAndDeletedAtIsNull(UUID id);

    List<Place> findByFeaturedTrueAndActiveTrueAndDeletedAtIsNull();
}
