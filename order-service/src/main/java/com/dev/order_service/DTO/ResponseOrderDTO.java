package com.dev.order_service.DTO;

import com.dev.order_service.enums.OrderStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record ResponseOrderDTO(
        UUID id,
        Integer orderNumber,
        UUID userId,
        UUID productId,
        Integer quantity,
        OrderStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}

