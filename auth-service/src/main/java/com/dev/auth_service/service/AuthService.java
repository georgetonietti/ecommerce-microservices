package com.dev.auth_service.service;

import com.dev.auth_service.DTO.AuthRequestDTO;
import com.dev.auth_service.DTO.RegisterRequestDTO;
import com.dev.auth_service.DTO.UserLoginResponse;
import com.dev.auth_service.DTO.UserRegisterResponse;
import com.dev.auth_service.client.UserClient;
import com.dev.auth_service.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserClient userClient;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;

    public String login(AuthRequestDTO request) {
        UserLoginResponse user = userClient.findByEmail(request.email());

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        if (!encoder.matches(request.password(), user.password())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwt.generateToken(user.email());
    }

    public String register(RegisterRequestDTO request) {
        UserRegisterResponse userResponse =  userClient.registerUser(request);

        return jwt.generateToken(userResponse.email());
    }
}
