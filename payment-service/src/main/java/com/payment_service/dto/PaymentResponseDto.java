package com.payment_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponseDto {
    private String paymentId;
    private String orderId;
    private String customerId;
    private Double Amount;
    private PaymentStatus paymentStatus;
    private LocalDateTime paymentDate;
    private String transactionId;
}
