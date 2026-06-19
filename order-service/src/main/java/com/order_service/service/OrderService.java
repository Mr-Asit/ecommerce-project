package com.order_service.service;

import com.order_service.dto.*;
import com.order_service.model.Order;
import com.order_service.model.OrderItem;
import com.order_service.repository.OrderItemRepository;
import com.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductClient productClient;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.productClient = productClient;
    }

    public OrderResponseDto placeOrder(OrderRequest requestDto){
        String orderId =generateOrderId();
        Double totalAmount=0.0;

        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequestDto itemRequest : requestDto.getItems()) {
            ProductResponseDto product = productClient.getProductName(itemRequest.getProductId());
            if (product == null) {
                throw new RuntimeException("Product not found: " + itemRequest.getProductId());
            }
            if (product.getStockQuantity() < itemRequest.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }
            productClient.updateStock(itemRequest.getProductId(), -itemRequest.getQuantity());

            double itemTotal = itemRequest.getQuantity() * product.getPrice();
            totalAmount += itemTotal;
            OrderItem orderItem = new OrderItem(
                    generateOrderItem(),
                    orderId,
                    itemRequest.getProductId(),
                    itemRequest.getQuantity(),
                    product.getPrice()
            );
            orderItems.add(orderItem);
        }

        Order order = new Order(
                orderId,
                requestDto.getCustomerId(),
                LocalDateTime.now(),
                totalAmount,
                OrderStatus.PENDING.name()
        );
        orderRepository.save(order);
        orderItemRepository.saveAll(orderItems);

        return new OrderResponseDto(
                order.getOrderId(),
                order.getCustomerId(),
                order.getOrderDate(),
                order.getTotalAmount(),
                order.getStatus(),
                orderItems
        );

    }
    public OrderResponseDto getOrderById(String orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
        List<OrderItem> orderItems = orderItemRepository.findByOrderId(orderId);

        return new OrderResponseDto(
                order.getOrderId(),
                order.getCustomerId(),
                order.getOrderDate(),
                order.getTotalAmount(),
                order.getStatus(),
                orderItems
        );
    }
    public OrderResponseDto updateOrderStatus(String orderId, String newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

        order.setStatus(newStatus);
        orderRepository.save(order);

        List<OrderItem> orderItems = orderItemRepository.findByOrderId(orderId);

        return new OrderResponseDto(
                order.getOrderId(),
                order.getCustomerId(),
                order.getOrderDate(),
                order.getTotalAmount(),
                order.getStatus(),
                orderItems
        );
    }
    public List<OrderResponseDto> getAllOrders() {
        List<Order> orders = orderRepository.findAll();  // fetch all orders
        List<OrderResponseDto> orderResponseDtos = new ArrayList<>();

        for (Order order : orders) {
            List<OrderItem> orderItems = orderItemRepository.findByOrderId(order.getOrderId());
            OrderResponseDto dto = new OrderResponseDto(
                    order.getOrderId(),
                    order.getCustomerId(),
                    order.getOrderDate(),
                    order.getTotalAmount(),
                    order.getStatus(),
                    orderItems
            );
            orderResponseDtos.add(dto);
        }
        return orderResponseDtos;
    }


    private String generateOrderId(){
       return "ord-"+ UUID.randomUUID().toString().substring(0,8);
    }
    private String generateOrderItem(){
        return "item-"+ UUID.randomUUID().toString().substring(0,8);
    }
}
