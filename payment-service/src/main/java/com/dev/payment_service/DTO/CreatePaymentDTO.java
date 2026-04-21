package com.dev.payment_service.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.UUID;

public record CreatePaymentDTO(
        @NotNull UUID orderId,
        @NotNull @Positive Double amount,
        @NotNull String paymentMethod
) {
}

