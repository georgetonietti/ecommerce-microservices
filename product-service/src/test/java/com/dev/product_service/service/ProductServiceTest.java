package com.dev.product_service.service;

import com.dev.product_service.DTO.CreateProductDTO;
import com.dev.product_service.DTO.ResponseProductDTO;
import com.dev.product_service.DTO.UpdateProductDTO;
import com.dev.product_service.entity.Product;
import com.dev.product_service.repository.ProductRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Captor
    private ArgumentCaptor<Product> productArgumentCaptor;

    @Captor
    private ArgumentCaptor<UUID> uuidArgumentCaptor;

    @Nested
    class CreateProduct {

        @Test
        @DisplayName("Should create a product successfully")
        void shouldCreateProductSuccessfully() {
            // Arrange
            Product product = Product
                    .builder()
                    .name("Test Product")
                    .description("Test Description")
                    .price(99.99)
                    .stock(10)
                    .build();

            doReturn(product).when(productRepository).save(productArgumentCaptor.capture());

            CreateProductDTO productDTO = new CreateProductDTO(
                    "Test Product",
                    "Test Description",
                    99.99,
                    10
            );

            // Act
            productService.createProduct(productDTO);

            // Assert
            Product capturedProduct = productArgumentCaptor.getValue();

            assertEquals(product.getName(), capturedProduct.getName());
            assertEquals(product.getDescription(), capturedProduct.getDescription());
            assertEquals(product.getPrice(), capturedProduct.getPrice());
            assertEquals(product.getStock(), capturedProduct.getStock());
            verify(productRepository, times(1)).save(capturedProduct);
        }

        @Test
        @DisplayName("Should throw an exception when product creation fails")
        void shouldThrowExceptionWhenProductCreationFails() {
            // Arrange
            CreateProductDTO productDTO = new CreateProductDTO(
                    "Test Product",
                    "Test Description",
                    99.99,
                    10
            );

            doThrow(new RuntimeException("Database error"))
                    .when(productRepository)
                    .save(any());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> productService.createProduct(productDTO));
            verify(productRepository, times(1)).save(any());
        }
    }

    @Nested
    class GetProductById {

        @Test
        @DisplayName("Should get a product by id successfully")
        void shouldGetProductByIdSuccessfully() {
            // Arrange
            Product product = Product
                    .builder()
                    .name("Test Product")
                    .description("Test Description")
                    .price(99.99)
                    .stock(10)
                    .build();

            doReturn(Optional.of(product)).when(productRepository).findById(uuidArgumentCaptor.capture());

            // Act
            ResponseProductDTO outputProduct = productService.getProductById(product.getId());

            // Assert
            assertNotNull(outputProduct);
            assertEquals(product.getId(), outputProduct.id());
            assertEquals(product.getId(), uuidArgumentCaptor.getValue());
            assertEquals(product.getName(), outputProduct.name());
            verify(productRepository, times(1)).findById(uuidArgumentCaptor.getValue());
        }

        @Test
        @DisplayName("Should throw an exception when product is not found")
        void shouldThrowExceptionWhenProductNotFound() {
            // Arrange
            UUID productId = UUID.randomUUID();
            doReturn(Optional.empty()).when(productRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> productService.getProductById(productId));
            verify(productRepository, times(1)).findById(uuidArgumentCaptor.getValue());
        }
    }

    @Nested
    class GetAllProducts {

        @Test
        @DisplayName("Should get all products successfully")
        void shouldGetAllProductsSuccessfully() {
            // Arrange
            Product product1 = Product
                    .builder()
                    .name("Product 1")
                    .description("Description 1")
                    .price(99.99)
                    .stock(10)
                    .build();

            Product product2 = Product
                    .builder()
                    .name("Product 2")
                    .description("Description 2")
                    .price(49.99)
                    .stock(5)
                    .build();

            List<Product> productList = List.of(product1, product2);

            doReturn(productList).when(productRepository).findAll();

            // Act
            List<ResponseProductDTO> products = productService.getAllProducts();

            // Assert
            assertNotNull(products);
            assertEquals(2, products.size());
            assertEquals(product1.getId(), products.get(0).id());
            assertEquals(product1.getName(), products.get(0).name());
            assertEquals(product2.getId(), products.get(1).id());
            assertEquals(product2.getName(), products.get(1).name());
            verify(productRepository, times(1)).findAll();
        }

        @Test
        @DisplayName("Should throw an exception when no products are found")
        void shouldThrowExceptionWhenNoProductsFound() {
            // Arrange
            doReturn(List.of()).when(productRepository).findAll();

            // Act + Assert
            assertThrows(RuntimeException.class, () -> productService.getAllProducts());
            verify(productRepository, times(1)).findAll();
        }
    }

    @Nested
    class UpdateProduct {

        @Test
        @DisplayName("Should update product name successfully")
        void shouldUpdateProductNameSuccessfully() {
            // Arrange
            Product product = Product
                    .builder()
                    .name("Old Name")
                    .description("Test Description")
                    .price(99.99)
                    .stock(10)
                    .build();

            UpdateProductDTO updatedProductDTO = new UpdateProductDTO(
                    "New Name",
                    "",
                    null,
                    null
            );

            doReturn(Optional.of(product)).when(productRepository).findById(uuidArgumentCaptor.capture());
            doReturn(product).when(productRepository).save(productArgumentCaptor.capture());

            // Act
            productService.updateProduct(product.getId(), updatedProductDTO);

            // Assert
            UUID idCaptured = uuidArgumentCaptor.getValue();
            Product productCaptured = productArgumentCaptor.getValue();

            assertEquals(product.getId(), idCaptured);
            assertEquals(product.getId(), productCaptured.getId());
            assertEquals("New Name", productCaptured.getName());
            verify(productRepository, times(1)).findById(idCaptured);
            verify(productRepository, times(1)).save(productCaptured);
        }

        @Test
        @DisplayName("Should update product price successfully")
        void shouldUpdateProductPriceSuccessfully() {
            // Arrange
            Product product = Product
                    .builder()
                    .name("Product Name")
                    .description("Test Description")
                    .price(99.99)
                    .stock(10)
                    .build();

            UpdateProductDTO updatedProductDTO = new UpdateProductDTO(
                    "",
                    "",
                    49.99,
                    null
            );

            doReturn(Optional.of(product)).when(productRepository).findById(uuidArgumentCaptor.capture());
            doReturn(product).when(productRepository).save(productArgumentCaptor.capture());

            // Act
            productService.updateProduct(product.getId(), updatedProductDTO);

            // Assert
            UUID idCaptured = uuidArgumentCaptor.getValue();
            Product productCaptured = productArgumentCaptor.getValue();

            assertEquals(product.getId(), idCaptured);
            assertEquals(49.99, productCaptured.getPrice());
            verify(productRepository, times(1)).findById(idCaptured);
            verify(productRepository, times(1)).save(productCaptured);
        }

        @Test
        @DisplayName("Should update product quantity successfully")
        void shouldUpdateProductQuantitySuccessfully() {
            // Arrange
            Product product = Product
                    .builder()
                    .name("Product Name")
                    .description("Test Description")
                    .price(99.99)
                    .stock(10)
                    .build();

            UpdateProductDTO updatedProductDTO = new UpdateProductDTO(
                    "",
                    "",
                    null,
                    20
            );

            doReturn(Optional.of(product)).when(productRepository).findById(uuidArgumentCaptor.capture());
            doReturn(product).when(productRepository).save(productArgumentCaptor.capture());

            // Act
            productService.updateProduct(product.getId(), updatedProductDTO);

            // Assert
            UUID idCaptured = uuidArgumentCaptor.getValue();
            Product productCaptured = productArgumentCaptor.getValue();

            assertEquals(product.getId(), idCaptured);
            assertEquals(20, productCaptured.getStock());
            verify(productRepository, times(1)).findById(idCaptured);
            verify(productRepository, times(1)).save(productCaptured);
        }

        @Test
        @DisplayName("Should update multiple product fields successfully")
        void shouldUpdateMultipleProductFieldsSuccessfully() {
            // Arrange
            Product product = Product
                    .builder()
                    .name("Old Name")
                    .description("Old Description")
                    .price(99.99)
                    .stock(10)
                    .build();

            UpdateProductDTO updatedProductDTO = new UpdateProductDTO(
                    "New Name",
                    "New Description",
                    49.99,
                    5
            );

            doReturn(Optional.of(product)).when(productRepository).findById(uuidArgumentCaptor.capture());
            doReturn(product).when(productRepository).save(productArgumentCaptor.capture());

            // Act
            productService.updateProduct(product.getId(), updatedProductDTO);

            // Assert
            UUID idCaptured = uuidArgumentCaptor.getValue();
            Product productCaptured = productArgumentCaptor.getValue();

            assertEquals(product.getId(), idCaptured);
            assertEquals("New Name", productCaptured.getName());
            assertEquals("New Description", productCaptured.getDescription());
            assertEquals(49.99, productCaptured.getPrice());
            assertEquals(5, productCaptured.getStock());
            verify(productRepository, times(1)).findById(idCaptured);
            verify(productRepository, times(1)).save(productCaptured);
        }

        @Test
        @DisplayName("Should throw an exception when product is not found")
        void shouldThrowExceptionWhenProductNotFound() {
            // Arrange
            UUID productId = UUID.randomUUID();
            doReturn(Optional.empty()).when(productRepository).findById(uuidArgumentCaptor.capture());

            UpdateProductDTO updateDTO = new UpdateProductDTO("New Name", "", 49.99, null);

            // Act + Assert
            assertThrows(RuntimeException.class, () -> productService.updateProduct(productId, updateDTO));
            verify(productRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(productRepository, never()).save(any());
        }
    }

    @Nested
    class DeleteProduct {

        @Test
        @DisplayName("Should delete a product successfully")
        void shouldDeleteProductSuccessfully() {
            // Arrange
            Product product = Product
                    .builder()
                    .name("Test Product")
                    .description("Test Description")
                    .price(99.99)
                    .stock(10)
                    .build();

            doReturn(Optional.of(product)).when(productRepository).findById(uuidArgumentCaptor.capture());
            doNothing().when(productRepository).delete(productArgumentCaptor.capture());

            // Act
            productService.deleteProduct(product.getId());

            // Assert
            assertEquals(product.getId(), uuidArgumentCaptor.getValue());
            assertEquals(product, productArgumentCaptor.getValue());
            verify(productRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(productRepository, times(1)).delete(productArgumentCaptor.getValue());
        }

        @Test
        @DisplayName("Should throw an exception when product is not found")
        void shouldThrowExceptionWhenProductNotFound() {
            // Arrange
            UUID productId = UUID.randomUUID();
            doReturn(Optional.empty()).when(productRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> productService.deleteProduct(productId));
            verify(productRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(productRepository, never()).delete(any());
        }
    }
}

