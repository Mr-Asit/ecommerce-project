package com.ecom.Product_service.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class ProductRequestDto {
    private String productId;
    private String name;
    private String description;
    private Double price;
    private Integer stockQuantity;
    private String categoryId;;
}
