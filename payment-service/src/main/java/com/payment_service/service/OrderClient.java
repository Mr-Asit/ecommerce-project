package com.payment_service.service;

import com.payment_service.dto.OrderStatusUpdateDto;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Component
public class OrderClient {

    private final RestTemplate restTemplate;

    public OrderClient(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }
    public void updateOrderStatus(String orderId, String status){
            // URL pattern with path variable
            String url = "http://localhost:8081/order/orders/"+orderId+"/status?status=" + status;
        OrderStatusUpdateDto request = new OrderStatusUpdateDto();
        request.setStatus(status);
        restTemplate.patchForObject(url, request, OrderStatusUpdateDto.class, orderId);
        }
    }


