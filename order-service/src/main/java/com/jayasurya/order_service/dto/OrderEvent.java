package com.jayasurya.order_service.dto;



import java.math.BigDecimal;

public record OrderEvent(
        String orderId,
        String productId,
        Integer quantity,
        String customerId,
        BigDecimal totalAmount
) {}