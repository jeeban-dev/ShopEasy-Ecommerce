package com.ecommerce.backend.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ecommerce.backend.dto.ProductDto;

/**
 * Service interface for Product operations.
 */
public interface ProductService {
    ProductDto.ProductResponse createProduct(ProductDto.ProductRequest request);
    ProductDto.ProductResponse getProductById(Long id);
    Page<ProductDto.ProductResponse> getAllProducts(Pageable pageable);
    Page<ProductDto.ProductResponse> getProductsByCategory(Long categoryId, Pageable pageable);
    Page<ProductDto.ProductResponse> searchProducts(String keyword, Pageable pageable);
    ProductDto.ProductResponse updateProduct(Long id, ProductDto.ProductRequest request);
    void deleteProduct(Long id);
}
