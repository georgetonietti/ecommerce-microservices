package com.dev.user_service.DTO;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;

public record UpdateUserDTO(
        String name,
        @Email String email
) {
    @AssertTrue(message = "Pelo menos um campo (name ou email) deve ser informado")
    public boolean isAtLeastOneFieldProvided() {
        return (name != null && !name.isBlank()) ||
                (email != null && !email.isBlank());
    }
}
