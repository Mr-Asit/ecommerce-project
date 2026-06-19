package com.order_service.service;

import com.order_service.dto.ProductResponseDto;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductClient {
    private final RestTemplate restTemplate;


    public ProductClient(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    public ProductResponseDto getProductName(String productId) {
        String url = "http://localhost:8080/product/{productId}";
        return restTemplate.getForObject(url, ProductResponseDto.class, productId);
    }

    public Void updateStock(String productId, int quantity) {
        String url = "http://localhost:8080/product/{productId}/stock?stockQuantity={quantity}";
        restTemplate.exchange(url, HttpMethod.PATCH, null, ProductResponseDto.class, productId, quantity);
        return null; // or handle as needed
    }

}
