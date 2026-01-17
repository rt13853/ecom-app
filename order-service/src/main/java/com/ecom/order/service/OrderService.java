package com.ecom.order.service;

import com.ecom.order.client.InventoryClient;
import com.ecom.order.dto.OrderRequest;
import com.ecom.order.dto.OrderResponse;
import com.ecom.order.entity.Order;
import com.ecom.order.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;

    public OrderService(OrderRepository orderRepository, InventoryClient inventoryClient) {
        this.orderRepository = orderRepository;
        this.inventoryClient = inventoryClient;
    }

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        boolean updated = inventoryClient.updateInventory(
                request.getProductId(), 
                request.getQuantity()
        );

        String status = updated ? "CONFIRMED" : "FAILED";
        Order order = new Order(
                request.getProductId(),
                request.getQuantity(),
                status,
                LocalDateTime.now()
        );

        Order saved = orderRepository.save(order);
        return toResponse(saved);
    }

    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getOrderId(),
                order.getProductId(),
                order.getQuantity(),
                order.getStatus(),
                order.getOrderDate()
        );
    }
}
