package com.dev.payment_service.DTO;

import com.dev.payment_service.enums.PaymentStatus;
import jakarta.validation.constraints.AssertTrue;

public record UpdatePaymentDTO(
        PaymentStatus status
) {
    @AssertTrue(message = "Status must be provided")
    public boolean isStatusProvided() {
        return status != null;
    }
}

