package com.ecom.Product_service.service;

import com.ecom.Product_service.dto.ProductRequestDto;
import com.ecom.Product_service.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);
    ProductResponseDto getProductById(String productId);
    List<ProductResponseDto> getAllProducts();
    ProductResponseDto updateStock(String productId,Integer stockQuantity);
}
