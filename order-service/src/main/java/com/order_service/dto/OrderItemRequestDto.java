package com.order_service.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderItemRequestDto {
    private String productId;
    private Integer quantity;
}
