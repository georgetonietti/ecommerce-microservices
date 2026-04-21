package com.dev.payment_service.integration;

import com.dev.payment_service.DTO.CreatePaymentDTO;
import com.dev.payment_service.service.PaymentService;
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
    private PaymentService paymentService;

    @Test
    void shouldCreateAndFetchUser() {
        // Arrange
        UUID paymentId = UUID.randomUUID();
        CreatePaymentDTO dto = new CreatePaymentDTO(
                paymentId,
                750.00,
                "PIX"
        );

        // Act
        paymentService.createPayment(dto);

        var payments = paymentService.getAllPayments();

        // Assert
        assertEquals(1, payments.size());
        assertEquals(paymentId, payments.get(0).orderId());
        assertEquals(750.00, payments.get(0).amount());
        assertEquals("PIX", payments.get(0).paymentMethod());
    }
}
