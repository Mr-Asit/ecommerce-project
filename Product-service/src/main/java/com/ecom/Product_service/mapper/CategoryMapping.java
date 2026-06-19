package com.ecom.Product_service.mapper;

import com.ecom.Product_service.dto.CategoryResponseDto;
import com.ecom.Product_service.dto.CategoryWithProductsResponseDto;
import com.ecom.Product_service.dto.ProductResponseDto;
import com.ecom.Product_service.model.Category;

import java.util.List;
import java.util.stream.Collectors;

public class CategoryMapping {
    public static CategoryResponseDto toCategoryResponseDto(Category category){
        CategoryResponseDto responseDto = new CategoryResponseDto();
        responseDto.setCategoryId(category.getCategoryId());
        responseDto.setCategoryName(category.getCategoryName());
        responseDto.setDescription(category.getDescription());
        return  responseDto;

    }

    public static Category toCategoryEntity(CategoryResponseDto categoryResponseDto){
        Category category =new Category();
        category.setCategoryId(categoryResponseDto.getCategoryId());
        category.setCategoryName(categoryResponseDto.getCategoryName());
        category.setDescription(categoryResponseDto.getDescription());
        return category;
    }
    public static CategoryWithProductsResponseDto toCategoryWithProductsDto(Category category) {
        CategoryWithProductsResponseDto dto = new CategoryWithProductsResponseDto();
        dto.setCategoryId(category.getCategoryId());
        dto.setCategoryName(category.getCategoryName());
        dto.setDescription(category.getDescription());

        List<ProductResponseDto> productDtos = category.getProducts().stream()
                .map(product -> {
                    ProductResponseDto pDto = new ProductResponseDto();
                    pDto.setProductId(product.getProductId());
                    pDto.setName(product.getName());
                    pDto.setPrice(product.getPrice());
                    // map other fields
                    return pDto;
                }).collect(Collectors.toList());
        dto.setProducts(productDtos);
        return dto;
    }

}
