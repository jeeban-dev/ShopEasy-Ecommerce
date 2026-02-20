package com.ecommerce.backend.service;


import java.util.List;

import com.ecommerce.backend.dto.CategoryDto;

/**
 * Service interface for Category operations.
 */
public interface CategoryService {
    CategoryDto.CategoryResponse createCategory(CategoryDto.CategoryRequest request);
    CategoryDto.CategoryResponse getCategoryById(Long id);
    List<CategoryDto.CategoryResponse> getAllCategories();
    CategoryDto.CategoryResponse updateCategory(Long id, CategoryDto.CategoryRequest request);
    void deleteCategory(Long id);
}
