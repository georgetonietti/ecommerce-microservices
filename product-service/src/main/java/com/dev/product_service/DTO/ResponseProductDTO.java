package com.dev.product_service.DTO;

import java.util.UUID;

public record ResponseProductDTO(
        UUID id,
        String name,
        String description,
        Double price,
        Integer stock
) {
}

