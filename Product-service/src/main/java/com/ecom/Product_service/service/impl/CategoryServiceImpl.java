package com.ecom.Product_service.service.impl;

import com.ecom.Product_service.dto.CategoryRequestDto;
import com.ecom.Product_service.dto.CategoryResponseDto;
import com.ecom.Product_service.dto.CategoryWithProductsResponseDto;
import com.ecom.Product_service.mapper.CategoryMapping;
import com.ecom.Product_service.model.Category;
import com.ecom.Product_service.repository.CategoryRepository;
import com.ecom.Product_service.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {
        Category category =new Category();
        category.setCategoryName(categoryRequestDto.getCategoryName());
        category.setDescription(categoryRequestDto.getDescription());
        Category save = categoryRepository.save(category);
        return CategoryMapping.toCategoryResponseDto(save);

    }
    @Override
    public List<CategoryResponseDto> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(CategoryMapping::toCategoryResponseDto)
                .collect(Collectors.toList());
    }
    @Override
    public CategoryWithProductsResponseDto getCategoryWithProducts(String categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));

        return CategoryMapping.toCategoryWithProductsDto(category);
    }




    @Override
    public CategoryWithProductsResponseDto getAllCategories(String categoryId) {
        return null;
    }




    @Override
    public CategoryResponseDto updateCategory(String categoryId, CategoryResponseDto responseDto) {
        return null;
    }

    @Override
    public void deleteCategory(String categoryId) {

    }
}
