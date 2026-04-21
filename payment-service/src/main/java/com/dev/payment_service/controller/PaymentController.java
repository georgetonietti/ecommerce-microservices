package com.dev.payment_service.controller;

import com.dev.payment_service.DTO.CreatePaymentDTO;
import com.dev.payment_service.DTO.ResponsePaymentDTO;
import com.dev.payment_service.DTO.UpdatePaymentDTO;
import com.dev.payment_service.service.PaymentService;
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
@RequestMapping("/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    @Operation(description = "Endpoint responsible for creating a new payment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Payment created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<Void> createPayment(@RequestBody @Valid CreatePaymentDTO paymentDTO) {
        paymentService.createPayment(paymentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    @Operation(description = "Endpoint responsible for fetching a payment by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Payment found successfully"),
            @ApiResponse(responseCode = "404", description = "Payment not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<ResponsePaymentDTO> getPaymentById(@PathVariable("id") UUID id) {
        ResponsePaymentDTO payment = paymentService.getPaymentById(id);
        return ResponseEntity.ok(payment);
    }

    @GetMapping()
    @Operation(description = "Endpoint responsible for listing all registered payments")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Payment list returned successfully"),
            @ApiResponse(responseCode = "404", description = "No payments found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<List<ResponsePaymentDTO>> getAllPayments() {
        List<ResponsePaymentDTO> payments = paymentService.getAllPayments();
        return ResponseEntity.ok(payments);
    }

    @PatchMapping("/{id}")
    @Operation(description = "Endpoint responsible for updating payment status")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Payment updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request or invalid status transition"),
            @ApiResponse(responseCode = "404", description = "Payment not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<ResponsePaymentDTO> updatePaymentById(@PathVariable("id") UUID id,
                                                          @RequestBody @Valid UpdatePaymentDTO paymentDTO) {
        ResponsePaymentDTO payment = paymentService.updatePayment(id, paymentDTO);
        return ResponseEntity.ok(payment);
    }

    @DeleteMapping("/{id}")
    @Operation(description = "Endpoint responsible for deleting a specific payment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Payment deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Payment not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<Void> deletePaymentById(@PathVariable("id") UUID id) {
        paymentService.deletePayment(id);
        return ResponseEntity.ok().build();
    }
}

