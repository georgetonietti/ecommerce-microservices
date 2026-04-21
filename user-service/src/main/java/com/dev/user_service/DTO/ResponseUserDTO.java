package com.dev.user_service.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ResponseUserDTO(
        UUID id,
        String name,
        String email
) {
}
