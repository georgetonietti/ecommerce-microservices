package com.dev.order_service.DTO;

import com.dev.order_service.enums.OrderStatus;
import jakarta.validation.constraints.AssertTrue;

public record UpdateOrderDTO(
        OrderStatus status
) {
    @AssertTrue(message = "Status must be provided")
    public boolean isStatusProvided() {
        return status != null;
    }
}

