package com.dev.order_service.integration;

import com.dev.order_service.DTO.CreateOrderDTO;
import com.dev.order_service.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Testcontainers
@SpringBootTest
public class OrderIntegrationTest {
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
    private OrderService orderService;

    @Test
    void shouldCreateAndFetchUser() {
        // Arrange
        UUID userId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        CreateOrderDTO dto = new CreateOrderDTO(
                userId,
                productId,
                2
        );

        // Act
        orderService.createOrder(dto);

        var orders = orderService.getAllOrders();

        // Assert
        assertEquals(1, orders.size());
        assertEquals(userId, orders.get(0).userId());
        assertEquals(productId, orders.get(0).productId());
        assertEquals(2, orders.get(0).quantity());
    }
}
