package com.dev.auth_service.DTO;

public record UserLoginResponse(
        String email,
        String password
) {
}
