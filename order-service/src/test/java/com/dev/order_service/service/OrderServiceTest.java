package com.dev.order_service.service;

import com.dev.order_service.DTO.CreateOrderDTO;
import com.dev.order_service.DTO.ResponseOrderDTO;
import com.dev.order_service.DTO.UpdateOrderDTO;
import com.dev.order_service.entity.Order;
import com.dev.order_service.enums.OrderStatus;
import com.dev.order_service.repository.OrderRepository;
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
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    @Captor
    private ArgumentCaptor<Order> orderArgumentCaptor;

    @Captor
    private ArgumentCaptor<UUID> uuidArgumentCaptor;

    @Nested
    class CreateOrder {

        @Test
        @DisplayName("Should create an order successfully")
        void shouldCreateOrderSuccessfully() {
            // Arrange
            UUID userId = UUID.randomUUID();
            UUID productId = UUID.randomUUID();

            Order order = Order.builder()
                    .userId(userId)
                    .productId(productId)
                    .quantity(5)
                    .status(OrderStatus.CREATED)
                    .build();

            doReturn(order).when(orderRepository).save(orderArgumentCaptor.capture());

            CreateOrderDTO orderDTO = new CreateOrderDTO(userId, productId, 5);

            // Act
            orderService.createOrder(orderDTO);

            // Assert
            Order capturedOrder = orderArgumentCaptor.getValue();

            assertEquals(userId, capturedOrder.getUserId());
            assertEquals(productId, capturedOrder.getProductId());
            assertEquals(5, capturedOrder.getQuantity());
            assertEquals(OrderStatus.CREATED, capturedOrder.getStatus());
            verify(orderRepository, times(1)).save(capturedOrder);
        }

        @Test
        @DisplayName("Should throw an exception when order creation fails")
        void shouldThrowExceptionWhenOrderCreationFails() {
            // Arrange
            UUID userId = UUID.randomUUID();
            UUID productId = UUID.randomUUID();

            CreateOrderDTO orderDTO = new CreateOrderDTO(userId, productId, 5);

            doThrow(new RuntimeException("Database error"))
                    .when(orderRepository)
                    .save(any());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> orderService.createOrder(orderDTO));
            verify(orderRepository, times(1)).save(any());
        }
    }

    @Nested
    class GetOrderById {

        @Test
        @DisplayName("Should get an order by id successfully")
        void shouldGetOrderByIdSuccessfully() {
            // Arrange
            UUID userId = UUID.randomUUID();
            UUID productId = UUID.randomUUID();

            Order order = Order.builder()
                    .userId(userId)
                    .productId(productId)
                    .quantity(5)
                    .status(OrderStatus.CREATED)
                    .build();

            doReturn(Optional.of(order)).when(orderRepository).findById(uuidArgumentCaptor.capture());

            // Act
            ResponseOrderDTO outputOrder = orderService.getOrderById(order.getId());

            // Assert
            assertNotNull(outputOrder);
            assertEquals(order.getId(), outputOrder.id());
            assertEquals(userId, outputOrder.userId());
            verify(orderRepository, times(1)).findById(uuidArgumentCaptor.getValue());
        }

        @Test
        @DisplayName("Should throw an exception when order is not found")
        void shouldThrowExceptionWhenOrderNotFound() {
            // Arrange
            UUID orderId = UUID.randomUUID();
            doReturn(Optional.empty()).when(orderRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> orderService.getOrderById(orderId));
            verify(orderRepository, times(1)).findById(uuidArgumentCaptor.getValue());
        }
    }

    @Nested
    class GetAllOrders {

        @Test
        @DisplayName("Should get all orders successfully")
        void shouldGetAllOrdersSuccessfully() {
            // Arrange
            UUID userId1 = UUID.randomUUID();
            UUID productId1 = UUID.randomUUID();

            Order order1 = Order.builder()
                    .userId(userId1)
                    .productId(productId1)
                    .quantity(5)
                    .status(OrderStatus.CREATED)
                    .build();

            Order order2 = Order.builder()
                    .userId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .quantity(3)
                    .status(OrderStatus.CONFIRMED)
                    .build();

            List<Order> orderList = List.of(order1, order2);

            doReturn(orderList).when(orderRepository).findAll();

            // Act
            List<ResponseOrderDTO> orders = orderService.getAllOrders();

            // Assert
            assertNotNull(orders);
            assertEquals(2, orders.size());
            assertEquals(order1.getId(), orders.get(0).id());
            assertEquals(order2.getId(), orders.get(1).id());
            verify(orderRepository, times(1)).findAll();
        }

        @Test
        @DisplayName("Should throw an exception when no orders are found")
        void shouldThrowExceptionWhenNoOrdersFound() {
            // Arrange
            doReturn(List.of()).when(orderRepository).findAll();

            // Act + Assert
            assertThrows(RuntimeException.class, () -> orderService.getAllOrders());
            verify(orderRepository, times(1)).findAll();
        }
    }

    @Nested
    class UpdateOrder {

        @Test
        @DisplayName("Should update order status successfully")
        void shouldUpdateOrderStatusSuccessfully() {
            // Arrange
            Order order = Order.builder()
                    .userId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .quantity(5)
                    .status(OrderStatus.CREATED)
                    .build();

            UpdateOrderDTO updatedOrderDTO = new UpdateOrderDTO(OrderStatus.CONFIRMED);

            doReturn(Optional.of(order)).when(orderRepository).findById(uuidArgumentCaptor.capture());
            doReturn(order).when(orderRepository).save(orderArgumentCaptor.capture());

            // Act
            orderService.updateOrder(order.getId(), updatedOrderDTO);

            // Assert
            UUID idCaptured = uuidArgumentCaptor.getValue();
            Order orderCaptured = orderArgumentCaptor.getValue();

            assertEquals(order.getId(), idCaptured);
            assertEquals(OrderStatus.CONFIRMED, orderCaptured.getStatus());
            verify(orderRepository, times(1)).findById(idCaptured);
            verify(orderRepository, times(1)).save(orderCaptured);
        }

        @Test
        @DisplayName("Should throw an exception when status transition is invalid")
        void shouldThrowExceptionWhenStatusTransitionIsInvalid() {
            // Arrange
            Order order = Order.builder()
                    .userId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .quantity(5)
                    .status(OrderStatus.SHIPPED)
                    .build();

            UpdateOrderDTO updatedOrderDTO = new UpdateOrderDTO(OrderStatus.CONFIRMED);

            doReturn(Optional.of(order)).when(orderRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> orderService.updateOrder(order.getId(), updatedOrderDTO));
            verify(orderRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(orderRepository, never()).save(any());
        }

        @Test
        @DisplayName("Should throw an exception when order is not found")
        void shouldThrowExceptionWhenOrderNotFound() {
            // Arrange
            UUID orderId = UUID.randomUUID();
            doReturn(Optional.empty()).when(orderRepository).findById(uuidArgumentCaptor.capture());

            UpdateOrderDTO updateDTO = new UpdateOrderDTO(OrderStatus.CONFIRMED);

            // Act + Assert
            assertThrows(RuntimeException.class, () -> orderService.updateOrder(orderId, updateDTO));
            verify(orderRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(orderRepository, never()).save(any());
        }
    }

    @Nested
    class DeleteOrder {

        @Test
        @DisplayName("Should delete an order successfully")
        void shouldDeleteOrderSuccessfully() {
            // Arrange
            Order order = Order.builder()
                    .userId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .quantity(5)
                    .status(OrderStatus.CREATED)
                    .build();

            doReturn(Optional.of(order)).when(orderRepository).findById(uuidArgumentCaptor.capture());
            doNothing().when(orderRepository).delete(orderArgumentCaptor.capture());

            // Act
            orderService.deleteOrder(order.getId());

            // Assert
            assertEquals(order.getId(), uuidArgumentCaptor.getValue());
            assertEquals(order, orderArgumentCaptor.getValue());
            verify(orderRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(orderRepository, times(1)).delete(orderArgumentCaptor.getValue());
        }

        @Test
        @DisplayName("Should throw an exception when order is not found")
        void shouldThrowExceptionWhenOrderNotFound() {
            // Arrange
            UUID orderId = UUID.randomUUID();
            doReturn(Optional.empty()).when(orderRepository).findById(uuidArgumentCaptor.capture());

            // Act + Assert
            assertThrows(RuntimeException.class, () -> orderService.deleteOrder(orderId));
            verify(orderRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(orderRepository, never()).delete(any());
        }
    }
}

