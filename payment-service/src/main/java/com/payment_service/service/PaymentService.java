package com.payment_service.service;

import com.payment_service.dto.PaymentRequestDto;
import com.payment_service.dto.PaymentResponseDto;
import com.payment_service.dto.PaymentStatus;
import com.payment_service.model.Payment;
import com.payment_service.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderClient orderClient;

    public PaymentService(PaymentRepository paymentRepository, OrderClient orderClient) {
        this.paymentRepository = paymentRepository;
        this.orderClient = orderClient;
    }
    public PaymentResponseDto processPayment(PaymentRequestDto paymentRequestDto){
        String paymentId =generatePaymentId();
        Payment payment = new Payment();
        payment.setPaymentId(paymentId);
        payment.setOrderId(paymentRequestDto.getOrderId());
        payment.setAmount(paymentRequestDto.getAmount());
        payment.setPaymentDate(LocalDateTime.now());
        boolean paymentSuccess = new Random().nextBoolean();
        if(paymentSuccess){
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
            payment.setTransactionId(UUID.randomUUID().toString());
            orderClient.updateOrderStatus(paymentRequestDto.getOrderId(), " CONFIRMED");
        }else{
            payment.setPaymentStatus(PaymentStatus.FAILED);
            payment.setTransactionId("N/A");
            orderClient.updateOrderStatus(paymentRequestDto.getOrderId(), " CONFIRMED");
        }
        paymentRepository.save(payment);

        PaymentResponseDto responseDto = new PaymentResponseDto();
        responseDto.setPaymentId(paymentId);
        responseDto.setOrderId(payment.getOrderId());
        responseDto.setAmount(payment.getAmount());
        responseDto.setPaymentStatus(payment.getPaymentStatus());
        responseDto.setTransactionId(payment.getTransactionId());
        return responseDto;
    }

    public PaymentResponseDto getPaymentByOrderId(String orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found for order id: " + orderId));

        PaymentResponseDto responseDto = new PaymentResponseDto();
        responseDto.setPaymentId(payment.getPaymentId());
        responseDto.setOrderId(payment.getOrderId());
        responseDto.setAmount(payment.getAmount());
        responseDto.setPaymentStatus(payment.getPaymentStatus());
        responseDto.setTransactionId(payment.getTransactionId());
        return responseDto;
    }

    private String generatePaymentId(){
        return "pay-" + UUID.randomUUID().toString().substring(0,8);
    }
}
