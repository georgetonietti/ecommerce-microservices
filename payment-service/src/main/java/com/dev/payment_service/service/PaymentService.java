package com.dev.payment_service.service;

import com.dev.payment_service.DTO.CreatePaymentDTO;
import com.dev.payment_service.DTO.ResponsePaymentDTO;
import com.dev.payment_service.DTO.UpdatePaymentDTO;
import com.dev.payment_service.entity.Payment;
import com.dev.payment_service.enums.PaymentStatus;
import com.dev.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public void createPayment(CreatePaymentDTO paymentDTO) {
        Payment payment = Payment.builder()
                .orderId(paymentDTO.orderId())
                .amount(paymentDTO.amount())
                .paymentMethod(paymentDTO.paymentMethod())
                .status(PaymentStatus.PENDING)
                .build();

        paymentRepository.save(payment);
    }

    public ResponsePaymentDTO getPaymentById(UUID id) {
        var payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));

        return mapToResponsePaymentDTO(payment);
    }

    public List<ResponsePaymentDTO> getAllPayments() {
        List<Payment> payments = paymentRepository.findAll();

        if (payments.isEmpty()) {
            throw new RuntimeException("No payments found");
        }

        return payments.stream()
                .map(this::mapToResponsePaymentDTO)
                .toList();
    }

    public ResponsePaymentDTO updatePayment(UUID id, UpdatePaymentDTO paymentDTO) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));

        if (paymentDTO.status() != null) {
            if (!payment.getStatus().canTransitionTo(paymentDTO.status())) {
                throw new RuntimeException("Invalid status transition from " + payment.getStatus() + " to " + paymentDTO.status());
            }
            payment.setStatus(paymentDTO.status());
        }

        Payment updatedPayment = paymentRepository.save(payment);
        return mapToResponsePaymentDTO(updatedPayment);
    }

    public void deletePayment(UUID id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));

        paymentRepository.delete(payment);
    }

    private ResponsePaymentDTO mapToResponsePaymentDTO(Payment payment) {
        return new ResponsePaymentDTO(
                payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getStatus(),
                payment.getCreatedAt(),
                payment.getUpdatedAt()
        );
    }
}

