package com.ecom.Product_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class CategoryWithProductsResponseDto extends CategoryResponseDto {
    private List<ProductResponseDto> products;
}


