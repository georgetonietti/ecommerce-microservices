package com.dev.product_service.integration;

import com.dev.product_service.DTO.CreateProductDTO;
import com.dev.product_service.service.ProductService;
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
public class ProductIntegrationTest {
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
    private ProductService productService;

    @Test
    void shouldCreateAndFetchUser() {
        // Arrange
        CreateProductDTO productDTO = new CreateProductDTO(
                    "TestProduct",
                    "TestDescription",
                    99.99,
                    10
            );

        // Act
        productService.createProduct(productDTO);

        var products = productService.getAllProducts();

        // Assert
        assertEquals(1, products.size());
        assertEquals("TestProduct", products.get(0).name());
    }
}
