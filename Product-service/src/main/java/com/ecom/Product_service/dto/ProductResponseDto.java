package com.ecom.Product_service.dto;

import lombok.Data;

@Data
public class ProductResponseDto {
    private String productId;
    private String name;
    private String description;
    private Double price;
    private Integer stockQuantity;
    private boolean inStock;
    private String categoryId;
    private String categoryName;;
}
