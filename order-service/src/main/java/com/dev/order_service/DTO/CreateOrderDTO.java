package com.dev.order_service.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.UUID;

public record CreateOrderDTO(
        @NotNull UUID userId,
        @NotNull UUID productId,
        @NotNull @Positive Integer quantity
) {
}

