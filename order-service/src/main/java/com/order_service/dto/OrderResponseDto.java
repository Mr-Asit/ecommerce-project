package com.order_service.dto;

import com.order_service.model.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDto {
    private String OrderId;
    private String customerId;
    private LocalDateTime orderDate;
    private Double totalAmount;
    private String status;
    private List<OrderItem> items;

}
