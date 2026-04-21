package com.dev.order_service.service;

import com.dev.order_service.DTO.CreateOrderDTO;
import com.dev.order_service.DTO.ResponseOrderDTO;
import com.dev.order_service.DTO.UpdateOrderDTO;
import com.dev.order_service.entity.Order;
import com.dev.order_service.enums.OrderStatus;
import com.dev.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    public void createOrder(CreateOrderDTO orderDTO) {
        Order order = Order.builder()
                .userId(orderDTO.userId())
                .productId(orderDTO.productId())
                .quantity(orderDTO.quantity())
                .status(OrderStatus.CREATED)
                .build();

        orderRepository.save(order);
    }

    public ResponseOrderDTO getOrderById(UUID id) {
        var order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        return mapToResponseOrderDTO(order);
    }

    public List<ResponseOrderDTO> getAllOrders() {
        List<Order> orders = orderRepository.findAll();

        if (orders.isEmpty()) {
            throw new RuntimeException("No orders found");
        }

        return orders.stream()
                .map(this::mapToResponseOrderDTO)
                .toList();
    }

    public ResponseOrderDTO updateOrder(UUID id, UpdateOrderDTO orderDTO) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        if (orderDTO.status() != null) {
            if (!order.getStatus().canTransitionTo(orderDTO.status())) {
                throw new RuntimeException("Invalid status transition from " + order.getStatus() + " to " + orderDTO.status());
            }
            order.setStatus(orderDTO.status());
        }

        Order updatedOrder = orderRepository.save(order);
        return mapToResponseOrderDTO(updatedOrder);
    }

    public void deleteOrder(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        orderRepository.delete(order);
    }

    private ResponseOrderDTO mapToResponseOrderDTO(Order order) {
        return new ResponseOrderDTO(
                order.getId(),
                order.getOrderNumber(),
                order.getUserId(),
                order.getProductId(),
                order.getQuantity(),
                order.getStatus(),
                order.getCreatedAt(),
                order.getUpdatedAt()
        );
    }
}

