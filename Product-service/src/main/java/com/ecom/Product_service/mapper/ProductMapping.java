package com.ecom.Product_service.mapper;

import com.ecom.Product_service.dto.ProductResponseDto;
import com.ecom.Product_service.model.Product;

public class ProductMapping {

    public static ProductResponseDto toProductResponseDto(Product product){
        ProductResponseDto responseDto =new ProductResponseDto();
        responseDto.setProductId(product.getProductId());
        responseDto.setName(product.getName());
        responseDto.setDescription(product.getDescription());
        responseDto.setPrice(product.getPrice());
        responseDto.setStockQuantity(product.getStockQuantity());
        responseDto.setInStock(product.getInStock());
        responseDto.setCategoryName(product.getCategory().getCategoryName());
        return responseDto;

    }
    public static Product toProductEntity(ProductResponseDto productResponseDto){
        Product product = new Product();
        product.setName(productResponseDto.getName());
        product.setDescription(productResponseDto.getDescription());
        product.setPrice(productResponseDto.getPrice());
        product.setStockQuantity(productResponseDto.getStockQuantity());
        product.setInStock(productResponseDto.isInStock());
        return product;

    }
}
