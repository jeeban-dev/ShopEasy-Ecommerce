package com.ecommerce.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class CategoryDto {

    // ========================
    // Category Request
    // ========================
    public static class CategoryRequest {

        @NotBlank(message = "Category name is required")
        @Size(max = 100, message = "Name must not exceed 100 characters")
        private String name;

        @Size(max = 500, message = "Description must not exceed 500 characters")
        private String description;

        public CategoryRequest() {}

        public CategoryRequest(String name, String description) {
            this.name = name;
            this.description = description;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    // ========================
    // Category Response
    // ========================
    public static class CategoryResponse {

        private Long id;
        private String name;
        private String description;
        private int productCount;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public CategoryResponse() {}

        public CategoryResponse(Long id, String name, String description,
                                int productCount,
                                LocalDateTime createdAt,
                                LocalDateTime updatedAt) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.productCount = productCount;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
        public CategoryResponse(Long id, String name, String description, int productCount) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.productCount = productCount;
        }


        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public int getProductCount() { return productCount; }
        public void setProductCount(int productCount) { this.productCount = productCount; }

        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

        public LocalDateTime getUpdatedAt() { return updatedAt; }
        public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    }
}

