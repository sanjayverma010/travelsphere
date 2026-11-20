package com.travelsphere.categories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlaceCategoryRepository extends JpaRepository<PlaceCategory, Long> {

    Optional<PlaceCategory> findBySlug(String slug);

    List<PlaceCategory> findByActiveTrueOrderBySortOrder();

    List<PlaceCategory> findByIsTourismTrue();

    @Query("SELECT c FROM PlaceCategory c WHERE c.parentCategory IS NULL AND c.active = true ORDER BY c.sortOrder")
    List<PlaceCategory> findRootCategoriesActive();

    @Query("SELECT c FROM PlaceCategory c WHERE c.parentCategory.id = :parentId AND c.active = true ORDER BY c.sortOrder")
    List<PlaceCategory> findByParentIdAndActive(Long parentId);
}
