package com.dev.order_service.controller;

import com.dev.order_service.DTO.CreateOrderDTO;
import com.dev.order_service.DTO.ResponseOrderDTO;
import com.dev.order_service.DTO.UpdateOrderDTO;
import com.dev.order_service.service.OrderService;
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
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @Operation(description = "Endpoint responsible for creating a new order")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Order created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<Void> createOrder(@RequestBody @Valid CreateOrderDTO orderDTO) {
        orderService.createOrder(orderDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    @Operation(description = "Endpoint responsible for fetching an order by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Order found successfully"),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<ResponseOrderDTO> getOrderById(@PathVariable("id") UUID id) {
        ResponseOrderDTO order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    @GetMapping()
    @Operation(description = "Endpoint responsible for listing all registered orders")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Order list returned successfully"),
            @ApiResponse(responseCode = "404", description = "No orders found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<List<ResponseOrderDTO>> getAllOrders() {
        List<ResponseOrderDTO> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    @PatchMapping("/{id}")
    @Operation(description = "Endpoint responsible for updating order status")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Order updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request or invalid status transition"),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<ResponseOrderDTO> updateOrderById(@PathVariable("id") UUID id,
                                                      @RequestBody @Valid UpdateOrderDTO orderDTO) {
        ResponseOrderDTO order = orderService.updateOrder(id, orderDTO);
        return ResponseEntity.ok(order);
    }

    @DeleteMapping("/{id}")
    @Operation(description = "Endpoint responsible for deleting a specific order")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Order deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<Void> deleteOrderById(@PathVariable("id") UUID id) {
        orderService.deleteOrder(id);
        return ResponseEntity.ok().build();
    }
}

