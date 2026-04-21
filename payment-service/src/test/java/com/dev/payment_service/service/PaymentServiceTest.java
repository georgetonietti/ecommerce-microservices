package com.dev.payment_service.service;

import com.dev.payment_service.DTO.CreatePaymentDTO;
import com.dev.payment_service.DTO.ResponsePaymentDTO;
import com.dev.payment_service.DTO.UpdatePaymentDTO;
import com.dev.payment_service.entity.Payment;
import com.dev.payment_service.enums.PaymentStatus;
import com.dev.payment_service.repository.PaymentRepository;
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
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentService paymentService;

    @Captor
    private ArgumentCaptor<Payment> paymentArgumentCaptor;

    @Captor
    private ArgumentCaptor<UUID> uuidArgumentCaptor;

    @Nested
    class CreatePayment {

        @Test
        @DisplayName("Should create a payment successfully")
        void shouldCreatePaymentSuccessfully() {
            // Arrange
            UUID orderId = UUID.randomUUID();

            Payment payment = Payment.builder()
                    .orderId(orderId)
                    .amount(100.00)
                    .paymentMethod("CREDIT_CARD")
                    .status(PaymentStatus.PENDING)
                    .build();

            doReturn(payment).when(paymentRepository).save(paymentArgumentCaptor.capture());

            CreatePaymentDTO paymentDTO = new CreatePaymentDTO(orderId, 100.00, "CREDIT_CARD");

            // Act
            paymentService.createPayment(paymentDTO);

            // Assert
            Payment capturedPayment = paymentArgumentCaptor.getValue();

            assertEquals(orderId, capturedPayment.getOrderId());
            assertEquals(100.00, capturedPayment.getAmount());
            assertEquals("CREDIT_CARD", capturedPayment.getPaymentMethod());
            assertEquals(PaymentStatus.PENDING, capturedPayment.getStatus());
            verify(paymentRepository, times(1)).save(capturedPayment);
        }

        @Test
        @DisplayName("Should throw an exception when payment creation fails")
        void shouldThrowExceptionWhenPaymentCreationFails() {
            // Arrange
            UUID orderId = UUID.randomUUID();

            CreatePaymentDTO paymentDTO = new CreatePaymentDTO(orderId, 100.00, "CREDIT_CARD");

            doThrow(new RuntimeException("Database error"))
                    .when(paymentRepository)
                    .save(any());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> paymentService.createPayment(paymentDTO));
            verify(paymentRepository, times(1)).save(any());
        }
    }

    @Nested
    class GetPaymentById {

        @Test
        @DisplayName("Should get a payment by id successfully")
        void shouldGetPaymentByIdSuccessfully() {
            // Arrange
            UUID orderId = UUID.randomUUID();

            Payment payment = Payment.builder()
                    .orderId(orderId)
                    .amount(100.00)
                    .paymentMethod("CREDIT_CARD")
                    .status(PaymentStatus.PENDING)
                    .build();

            doReturn(Optional.of(payment)).when(paymentRepository).findById(uuidArgumentCaptor.capture());

            // Act
            ResponsePaymentDTO outputPayment = paymentService.getPaymentById(payment.getId());

            // Assert
            assertNotNull(outputPayment);
            assertEquals(payment.getId(), outputPayment.id());
            assertEquals(orderId, outputPayment.orderId());
            verify(paymentRepository, times(1)).findById(uuidArgumentCaptor.getValue());
        }

        @Test
        @DisplayName("Should throw an exception when payment is not found")
        void shouldThrowExceptionWhenPaymentNotFound() {
            // Arrange
            UUID paymentId = UUID.randomUUID();
            doReturn(Optional.empty()).when(paymentRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> paymentService.getPaymentById(paymentId));
            verify(paymentRepository, times(1)).findById(uuidArgumentCaptor.getValue());
        }
    }

    @Nested
    class GetAllPayments {

        @Test
        @DisplayName("Should get all payments successfully")
        void shouldGetAllPaymentsSuccessfully() {
            // Arrange
            Payment payment1 = Payment.builder()
                    .orderId(UUID.randomUUID())
                    .amount(100.00)
                    .paymentMethod("CREDIT_CARD")
                    .status(PaymentStatus.PENDING)
                    .build();

            Payment payment2 = Payment.builder()
                    .orderId(UUID.randomUUID())
                    .amount(50.00)
                    .paymentMethod("DEBIT_CARD")
                    .status(PaymentStatus.COMPLETED)
                    .build();

            List<Payment> paymentList = List.of(payment1, payment2);

            doReturn(paymentList).when(paymentRepository).findAll();

            // Act
            List<ResponsePaymentDTO> payments = paymentService.getAllPayments();

            // Assert
            assertNotNull(payments);
            assertEquals(2, payments.size());
            assertEquals(payment1.getId(), payments.get(0).id());
            assertEquals(payment2.getId(), payments.get(1).id());
            verify(paymentRepository, times(1)).findAll();
        }

        @Test
        @DisplayName("Should throw an exception when no payments are found")
        void shouldThrowExceptionWhenNoPaymentsFound() {
            // Arrange
            doReturn(List.of()).when(paymentRepository).findAll();

            // Act + Assert
            assertThrows(RuntimeException.class, () -> paymentService.getAllPayments());
            verify(paymentRepository, times(1)).findAll();
        }
    }

    @Nested
    class UpdatePayment {

        @Test
        @DisplayName("Should update payment status successfully")
        void shouldUpdatePaymentStatusSuccessfully() {
            // Arrange
            Payment payment = Payment.builder()
                    .orderId(UUID.randomUUID())
                    .amount(100.00)
                    .paymentMethod("CREDIT_CARD")
                    .status(PaymentStatus.PENDING)
                    .build();

            UpdatePaymentDTO updatedPaymentDTO = new UpdatePaymentDTO(PaymentStatus.COMPLETED);

            doReturn(Optional.of(payment)).when(paymentRepository).findById(uuidArgumentCaptor.capture());
            doReturn(payment).when(paymentRepository).save(paymentArgumentCaptor.capture());

            // Act
            paymentService.updatePayment(payment.getId(), updatedPaymentDTO);

            // Assert
            UUID idCaptured = uuidArgumentCaptor.getValue();
            Payment paymentCaptured = paymentArgumentCaptor.getValue();

            assertEquals(payment.getId(), idCaptured);
            assertEquals(PaymentStatus.COMPLETED, paymentCaptured.getStatus());
            verify(paymentRepository, times(1)).findById(idCaptured);
            verify(paymentRepository, times(1)).save(paymentCaptured);
        }

        @Test
        @DisplayName("Should throw an exception when status transition is invalid")
        void shouldThrowExceptionWhenStatusTransitionIsInvalid() {
            // Arrange
            Payment payment = Payment.builder()
                    .orderId(UUID.randomUUID())
                    .amount(100.00)
                    .paymentMethod("CREDIT_CARD")
                    .status(PaymentStatus.COMPLETED)
                    .build();

            UpdatePaymentDTO updatedPaymentDTO = new UpdatePaymentDTO(PaymentStatus.PENDING);

            doReturn(Optional.of(payment)).when(paymentRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> paymentService.updatePayment(payment.getId(), updatedPaymentDTO));
            verify(paymentRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(paymentRepository, never()).save(any());
        }

        @Test
        @DisplayName("Should throw an exception when payment is not found")
        void shouldThrowExceptionWhenPaymentNotFound() {
            // Arrange
            UUID paymentId = UUID.randomUUID();
            doReturn(Optional.empty()).when(paymentRepository).findById(uuidArgumentCaptor.capture());

            UpdatePaymentDTO updateDTO = new UpdatePaymentDTO(PaymentStatus.COMPLETED);

            // Act + Assert
            assertThrows(RuntimeException.class, () -> paymentService.updatePayment(paymentId, updateDTO));
            verify(paymentRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(paymentRepository, never()).save(any());
        }
    }

    @Nested
    class DeletePayment {

        @Test
        @DisplayName("Should delete a payment successfully")
        void shouldDeletePaymentSuccessfully() {
            // Arrange
            Payment payment = Payment.builder()
                    .orderId(UUID.randomUUID())
                    .amount(100.00)
                    .paymentMethod("CREDIT_CARD")
                    .status(PaymentStatus.PENDING)
                    .build();

            doReturn(Optional.of(payment)).when(paymentRepository).findById(uuidArgumentCaptor.capture());
            doNothing().when(paymentRepository).delete(paymentArgumentCaptor.capture());

            // Act
            paymentService.deletePayment(payment.getId());

            // Assert
            assertEquals(payment.getId(), uuidArgumentCaptor.getValue());
            assertEquals(payment, paymentArgumentCaptor.getValue());
            verify(paymentRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(paymentRepository, times(1)).delete(paymentArgumentCaptor.getValue());
        }

        @Test
        @DisplayName("Should throw an exception when payment is not found")
        void shouldThrowExceptionWhenPaymentNotFound() {
            // Arrange
            UUID paymentId = UUID.randomUUID();
            doReturn(Optional.empty()).when(paymentRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> paymentService.deletePayment(paymentId));
            verify(paymentRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(paymentRepository, never()).delete(any());
        }
    }
}

