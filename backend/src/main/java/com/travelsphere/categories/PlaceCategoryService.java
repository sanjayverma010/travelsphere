package com.travelsphere.categories;

import com.travelsphere.categories.dto.CategoryDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlaceCategoryService {

    private final PlaceCategoryRepository categoryRepository;

    @Cacheable(value = "categories", key = "'all-active'")
    public List<CategoryDto> getAllActiveCategories() {
        log.debug("Fetching all active categories");
        return categoryRepository.findByActiveTrueOrderBySortOrder()
                .stream()
                .map(this::toCategoryDto)
                .collect(Collectors.toList());
    }

    @Cacheable(value = "categories", key = "'tourism'")
    public List<CategoryDto> getTourismCategories() {
        log.debug("Fetching tourism categories");
        return categoryRepository.findByIsTourismTrue()
                .stream()
                .map(this::toCategoryDto)
                .collect(Collectors.toList());
    }

    @Cacheable(value = "categories", key = "'tree'")
    public List<CategoryDto> getCategoryTree() {
        log.debug("Building category tree");
        List<PlaceCategory> roots = categoryRepository.findRootCategoriesActive();
        return roots.stream()
                .map(this::toCategoryDtoWithChildren)
                .collect(Collectors.toList());
    }

    public Optional<CategoryDto> getCategoryBySlug(String slug) {
        return categoryRepository.findBySlug(slug).map(this::toCategoryDto);
    }

    public Optional<PlaceCategory> getCategoryEntityBySlug(String slug) {
        return categoryRepository.findBySlug(slug);
    }

    public Optional<PlaceCategory> getCategoryEntityById(Long id) {
        return categoryRepository.findById(id);
    }

    @Transactional
    @CacheEvict(value = "categories", allEntries = true)
    public CategoryDto createCategory(PlaceCategory category) {
        log.info("Creating category: {}", category.getName());
        PlaceCategory saved = categoryRepository.save(category);
        return toCategoryDto(saved);
    }

    @Transactional
    @CacheEvict(value = "categories", allEntries = true)
    public Optional<CategoryDto> updateCategory(Long id, PlaceCategory updated) {
        return categoryRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setSlug(updated.getSlug());
            existing.setDescription(updated.getDescription());
            existing.setIconName(updated.getIconName());
            existing.setActive(updated.isActive());
            existing.setSortOrder(updated.getSortOrder());
            existing.setTourism(updated.isTourism());
            if (updated.getParentCategory() != null) {
                existing.setParentCategory(updated.getParentCategory());
            }
            log.info("Updated category id={}", id);
            return toCategoryDto(categoryRepository.save(existing));
        });
    }

    @Transactional
    @CacheEvict(value = "categories", allEntries = true)
    public void deleteCategory(Long id) {
        log.info("Deleting category id={}", id);
        categoryRepository.deleteById(id);
    }

    // ---- Mappers ----

    private CategoryDto toCategoryDto(PlaceCategory category) {
        return CategoryDto.builder()
                .id(category.getId())
                .name(category.getName())
                .slug(category.getSlug())
                .description(category.getDescription())
                .iconName(category.getIconName())
                .active(category.isActive())
                .sortOrder(category.getSortOrder())
                .isTourism(category.isTourism())
                .parentCategoryId(category.getParentCategory() != null ? category.getParentCategory().getId() : null)
                .build();
    }

    private CategoryDto toCategoryDtoWithChildren(PlaceCategory category) {
        CategoryDto dto = toCategoryDto(category);
        if (category.getSubCategories() != null && !category.getSubCategories().isEmpty()) {
            List<CategoryDto> children = category.getSubCategories().stream()
                    .filter(PlaceCategory::isActive)
                    .sorted((a, b) -> Integer.compare(a.getSortOrder(), b.getSortOrder()))
                    .map(this::toCategoryDtoWithChildren)
                    .collect(Collectors.toList());
            dto.setSubCategories(children);
        }
        return dto;
    }
}
