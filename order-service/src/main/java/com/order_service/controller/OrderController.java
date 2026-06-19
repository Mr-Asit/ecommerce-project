package com.order_service.controller;

import com.order_service.dto.OrderRequest;
import com.order_service.dto.OrderResponseDto;
import com.order_service.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/order")
    public OrderResponseDto placeOrder(@RequestBody OrderRequest orderRequest) {
        return orderService.placeOrder(orderRequest);
    }

    @GetMapping("/{orderId}")
    public OrderResponseDto getOrderById(@PathVariable String orderId) {
        return orderService.getOrderById(orderId);
    }

    @GetMapping
    public List<OrderResponseDto> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PatchMapping("/orders/{orderId}/status")
    public OrderResponseDto updateOrderStatus(
            @PathVariable String orderId,
            @RequestParam String status) {
        return orderService.updateOrderStatus(orderId, status);
    }

}

