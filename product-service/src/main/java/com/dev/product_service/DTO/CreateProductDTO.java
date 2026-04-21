package com.dev.product_service.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateProductDTO(
        @NotBlank @NotNull String name,
        String description,
        @NotNull @Positive Double price,
        @NotNull @Positive Integer stock
) {
}

