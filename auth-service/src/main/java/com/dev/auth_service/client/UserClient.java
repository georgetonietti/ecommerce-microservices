package com.dev.auth_service.client;

import com.dev.auth_service.DTO.RegisterRequestDTO;
import com.dev.auth_service.DTO.UserLoginResponse;
import com.dev.auth_service.DTO.UserRegisterResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "user-service",
        url = "${USER_SERVICE_URL}"
)
public interface UserClient {

    @GetMapping("/v1/users/email")
    UserLoginResponse findByEmail(@RequestParam("email") String email);

    @PostMapping("/v1/users")
    UserRegisterResponse registerUser(@RequestBody RegisterRequestDTO registerRequestDTO);
}
