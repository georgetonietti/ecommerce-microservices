package com.dev.product_service.DTO;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

public record UpdateProductDTO(
        String name,
        String description,
        @Positive Double price,
        @Min(0) Integer stock
) {
    @AssertTrue(message = "At least one field (name, description, price, or quantity) must be provided")
    public boolean isAtLeastOneFieldProvided() {
        return (name != null && !name.isBlank()) ||
                (description != null && !description.isBlank()) ||
                price != null ||
                stock != null;
    }
}

