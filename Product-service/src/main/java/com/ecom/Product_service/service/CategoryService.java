package com.ecom.Product_service.service;

import com.ecom.Product_service.dto.CategoryRequestDto;
import com.ecom.Product_service.dto.CategoryResponseDto;
import com.ecom.Product_service.dto.CategoryWithProductsResponseDto;

import java.util.List;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto);

    List<CategoryResponseDto> getAllCategories();

    CategoryWithProductsResponseDto getAllCategories(String categoryId);

    CategoryWithProductsResponseDto getCategoryWithProducts(String categoryId);

    CategoryResponseDto updateCategory(String categoryId, CategoryResponseDto responseDto);
    void deleteCategory(String categoryId);


}
