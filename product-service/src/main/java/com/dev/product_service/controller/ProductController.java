package com.dev.product_service.controller;

import com.dev.product_service.DTO.CreateProductDTO;
import com.dev.product_service.DTO.ResponseProductDTO;
import com.dev.product_service.DTO.UpdateProductDTO;
import com.dev.product_service.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @Operation(description = "Endpoint responsible for creating a new product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Product created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<Void> createProduct(@RequestBody @Valid CreateProductDTO productDTO) {
        productService.createProduct(productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    @Operation(description = "Endpoint responsible for fetching a product by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product found successfully"),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<ResponseProductDTO> getProductById(@PathVariable("id") UUID id) {
        ResponseProductDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping()
    @Operation(description = "Endpoint responsible for listing all registered products")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product list returned successfully"),
            @ApiResponse(responseCode = "404", description = "No products found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<List<ResponseProductDTO>> getAllProducts() {
        List<ResponseProductDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @PatchMapping("/{id}")
    @Operation(description = "Endpoint responsible for updating product data (name, description, price, and/or quantity)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request or no fields to update"),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<ResponseProductDTO> updateProductById(@PathVariable("id") UUID id,
                                                         @RequestBody @Valid UpdateProductDTO productDTO) {
        ResponseProductDTO product = productService.updateProduct(id, productDTO);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{id}")
    @Operation(description = "Endpoint responsible for deleting a specific product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<Void> deleteProductById(@PathVariable("id") UUID id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().build();
    }
}

