package com.travelsphere.categories;

import com.travelsphere.categories.dto.CategoryDto;
import com.travelsphere.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/places/categories")
@Slf4j
@RequiredArgsConstructor
public class PlaceCategoryController {

    private final PlaceCategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryDto>>> getAllCategories(
            @RequestParam(defaultValue = "false") boolean tourismOnly,
            @RequestParam(defaultValue = "false") boolean tree) {

        List<CategoryDto> categories;
        if (tree) {
            categories = categoryService.getCategoryTree();
        } else if (tourismOnly) {
            categories = categoryService.getTourismCategories();
        } else {
            categories = categoryService.getAllActiveCategories();
        }
        return ResponseEntity.ok(ApiResponse.success(categories));
    }

    @GetMapping("/{slug}")
    public ResponseEntity<ApiResponse<CategoryDto>> getCategoryBySlug(@PathVariable String slug) {
        return categoryService.getCategoryBySlug(slug)
                .map(cat -> ResponseEntity.ok(ApiResponse.success(cat)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
