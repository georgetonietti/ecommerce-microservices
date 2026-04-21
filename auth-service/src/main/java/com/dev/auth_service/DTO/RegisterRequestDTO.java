package com.dev.auth_service.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterRequestDTO(
        @NotBlank @NotNull String name,
        @NotBlank @NotNull @Email String email,
        @NotBlank @NotNull String password
) {
}
