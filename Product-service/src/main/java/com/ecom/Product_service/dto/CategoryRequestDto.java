package com.ecom.Product_service.dto;

import lombok.Data;

@Data
public class CategoryRequestDto {
    private String categoryId;
    private String categoryName;
    private String description;
}
