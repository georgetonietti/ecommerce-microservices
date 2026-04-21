package com.dev.product_service.service;

import com.dev.product_service.DTO.CreateProductDTO;
import com.dev.product_service.DTO.ResponseProductDTO;
import com.dev.product_service.DTO.UpdateProductDTO;
import com.dev.product_service.entity.Product;
import com.dev.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public void createProduct(CreateProductDTO productDTO) {
        Product product = Product.builder()
                .name(productDTO.name())
                .description(productDTO.description())
                .price(productDTO.price())
                .stock(productDTO.stock())
                .build();

        productRepository.save(product);
    }

    public ResponseProductDTO getProductById(UUID id) {
        var product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        return mapToResponseProductDTO(product);
    }

    public List<ResponseProductDTO> getAllProducts() {
        List<Product> products = productRepository.findAll();

        if (products.isEmpty()) {
            throw new RuntimeException("No products found");
        }

        return products.stream()
                .map(this::mapToResponseProductDTO)
                .toList();
    }

    public ResponseProductDTO updateProduct(UUID id, UpdateProductDTO productDTO) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        if (productDTO.name() != null && !productDTO.name().isBlank()) {
            product.setName(productDTO.name());
        }

        if (productDTO.description() != null && !productDTO.description().isBlank()) {
            product.setDescription(productDTO.description());
        }

        if (productDTO.price() != null) {
            product.setPrice(productDTO.price());
        }

        if (productDTO.stock() != null) {
            product.setStock(productDTO.stock());
        }

        Product updatedProduct = productRepository.save(product);
        return mapToResponseProductDTO(updatedProduct);
    }

    public void deleteProduct(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        productRepository.delete(product);
    }

    private ResponseProductDTO mapToResponseProductDTO(Product product) {
        return new ResponseProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock()
        );
    }
}
