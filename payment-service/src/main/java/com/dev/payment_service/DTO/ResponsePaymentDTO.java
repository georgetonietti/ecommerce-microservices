package com.dev.payment_service.DTO;

import com.dev.payment_service.enums.PaymentStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record ResponsePaymentDTO(
        UUID id,
        UUID orderId,
        Double amount,
        String paymentMethod,
        PaymentStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}

