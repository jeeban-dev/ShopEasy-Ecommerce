package com.ecommerce.backend.controller;

import com.ecommerce.backend.dto.ApiResponse;
import com.ecommerce.backend.dto.CategoryDto;
import com.ecommerce.backend.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Category CRUD operations.
 * GET endpoints are public; write operations require ADMIN role.
 */
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /**
     * GET /api/categories
     * Returns all categories.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryDto.CategoryResponse>>> getAllCategories() {
        List<CategoryDto.CategoryResponse> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(ApiResponse.success(categories,"Categories fetched successfully"));
    }

    /**
     * GET /api/categories/{id}
     * Returns a single category by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryDto.CategoryResponse>> getCategoryById(
            @PathVariable Long id) {
        CategoryDto.CategoryResponse category = categoryService.getCategoryById(id);
        return ResponseEntity.ok(ApiResponse.success(category,"Category fetched successfully"));
    }

    /**
     * POST /api/categories
     * Creates a new category. Requires ADMIN role.
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CategoryDto.CategoryResponse>> createCategory(
            @Valid @RequestBody CategoryDto.CategoryRequest request) {
        CategoryDto.CategoryResponse category = categoryService.createCategory(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(category,"Category created successfully"));
    }

    /**
     * PUT /api/categories/{id}
     * Updates an existing category. Requires ADMIN role.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CategoryDto.CategoryResponse>> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryDto.CategoryRequest request) {
        CategoryDto.CategoryResponse category = categoryService.updateCategory(id, request);
        return ResponseEntity.ok(ApiResponse.success(category,"Category updated successfully"));
    }

    /**
     * DELETE /api/categories/{id}
     * Deletes aa category. Requires ADMIN role.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok(ApiResponse.success(null,"Category deleted successfully"));
    }
}

