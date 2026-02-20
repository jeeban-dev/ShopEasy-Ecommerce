package com.ecommerce.backend.mapper;

import com.ecommerce.backend.dto.ProductDto;
import com.ecommerce.backend.entity.Category;
import com.ecommerce.backend.entity.Product;

public class ProductMapper {

    // ========================
    // Entity → Response DTO
    // ========================
    public static ProductDto.ProductResponse toResponse(Product product) {

        if (product == null) {
            return null;
        }

        return new ProductDto.ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getImageUrl(),
                product.getActive(),
                product.getCategory() != null ? product.getCategory().getId() : null,
                product.getCategory() != null ? product.getCategory().getName() : null,
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    // ========================
    // Request DTO → Entity
    // ========================
    public static Product toEntity(ProductDto.ProductRequest request, Category category) {

        if (request == null) {
            return null;
        }

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setImageUrl(request.getImageUrl());
        product.setActive(request.getActive());
        product.setCategory(category);

        return product;
    }

    // ========================
    // Update Existing Entity
    // ========================
    public static void updateEntity(Product product,
                                    ProductDto.ProductRequest request,
                                    Category category) {

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setImageUrl(request.getImageUrl());
        product.setActive(request.getActive());
        product.setCategory(category);
    }
}

