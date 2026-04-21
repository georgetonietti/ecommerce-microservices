package com.dev.user_service.integration;

import com.dev.user_service.DTO.CreateUserDTO;
import com.dev.user_service.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Testcontainers
@SpringBootTest
public class UserIntegrationTest {
    @Container
    static PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:17");

    @DynamicPropertySource
    static void config(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private UserService userService;

    @Test
    void shouldCreateAndFetchUser() {
        // Arrange
        CreateUserDTO dto = new CreateUserDTO(
                "testUser",
                "teste@email.com",
                "123"
        );

        // Act
        userService.createUser(dto);

        var users = userService.getAllUsers();

        // Assert
        assertEquals(1, users.size());
        assertEquals("testUser", users.get(0).name());
    }
}
