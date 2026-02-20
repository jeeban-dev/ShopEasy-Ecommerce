package com.ecommerce.backend.service.impl;

import com.ecommerce.backend.dto.CategoryDto;
import com.ecommerce.backend.exception.BadRequestException;
import com.ecommerce.backend.exception.ConflictException;
import com.ecommerce.backend.exception.ResourceNotFoundException;
import com.ecommerce.backend.entity.Category;
import com.ecommerce.backend.repository.CategoryRepository;
import com.ecommerce.backend.repository.ProductRepository;
import com.ecommerce.backend.service.CategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of CategoryService.
 */
@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository,
                                ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public CategoryDto.CategoryResponse createCategory(CategoryDto.CategoryRequest request) {
        if (categoryRepository.existsByName(request.getName())) {
            throw new ConflictException("Category already exists with name: " + request.getName());
        }
        Category category = new Category(request.getName(), request.getDescription());
        category = categoryRepository.save(category);
        return mapToResponse(category);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDto.CategoryResponse getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));
        return mapToResponse(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDto.CategoryResponse> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDto.CategoryResponse updateCategory(Long id, CategoryDto.CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        // Check name conflict only if name is changing
        if (!category.getName().equals(request.getName()) &&
                categoryRepository.existsByName(request.getName())) {
            throw new ConflictException("Category already exists with name: " + request.getName());
        }

        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category = categoryRepository.save(category);
        return mapToResponse(category);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        List<?> products = productRepository.findByCategoryId(id);
        if (!products.isEmpty()) {
            throw new BadRequestException(
                    "Cannot delete category with existing products. Please reassign or delete products first.");
        }

        categoryRepository.delete(category);
    }

    /**
     * Maps Category entity to CategoryResponse DTO.
     */
    private CategoryDto.CategoryResponse mapToResponse(Category category) {
        int productCount = productRepository.findByCategoryId(category.getId()).size();
        return new CategoryDto.CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription(),
                productCount
        );
    }
}
