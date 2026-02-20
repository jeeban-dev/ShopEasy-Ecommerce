package com.ecommerce.backend.mapper;

import com.ecommerce.backend.dto.CategoryDto;
import com.ecommerce.backend.entity.Category;

public class CategoryMapper {

    // ========================
    // Entity → Response DTO
    // ========================
    public static CategoryDto.CategoryResponse toResponse(Category category) {

        if (category == null) {
            return null;
        }

        int productCount = category.getProducts() != null
                ? category.getProducts().size()
                : 0;

        return new CategoryDto.CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription(),
                productCount,
                category.getCreatedAt(),
                category.getUpdatedAt()
        );
    }

    // ========================
    // Request DTO → Entity
    // ========================
    public static Category toEntity(CategoryDto.CategoryRequest request) {

        if (request == null) {
            return null;
        }

        Category category = new Category();
        category.setName(request.getName());
        category.setDescription(request.getDescription());

        return category;
    }

    // ========================
    // Update Existing Entity
    // ========================
    public static void updateEntity(Category category,
                                    CategoryDto.CategoryRequest request) {

        category.setName(request.getName());
        category.setDescription(request.getDescription());
    }
}

