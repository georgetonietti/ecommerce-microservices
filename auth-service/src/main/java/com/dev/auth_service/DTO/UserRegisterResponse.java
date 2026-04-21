package com.dev.auth_service.DTO;

import java.util.UUID;

public record UserRegisterResponse(
        UUID id,
        String name,
        String email
) {
}
