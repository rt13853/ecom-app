package com.ecom.order.service;

import com.ecom.order.client.InventoryClient;
import com.ecom.order.dto.OrderRequest;
import com.ecom.order.dto.OrderResponse;
import com.ecom.order.entity.Order;
import com.ecom.order.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private InventoryClient inventoryClient;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        orderService = new OrderService(orderRepository, inventoryClient);
    }

    @Test
    void testCreateOrder_Success() {
        OrderRequest request = new OrderRequest(101L, 10);
        Order savedOrder = new Order(101L, 10, "CONFIRMED", LocalDateTime.now());
        savedOrder.setOrderId(1L);

        when(inventoryClient.updateInventory(101L, 10)).thenReturn(true);
        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        OrderResponse response = orderService.createOrder(request);

        assertNotNull(response);
        assertEquals("CONFIRMED", response.getStatus());
        assertEquals(101L, response.getProductId());
        verify(inventoryClient, times(1)).updateInventory(101L, 10);
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void testCreateOrder_InsufficientInventory() {
        OrderRequest request = new OrderRequest(101L, 1000);
        Order savedOrder = new Order(101L, 1000, "FAILED", LocalDateTime.now());
        savedOrder.setOrderId(2L);

        when(inventoryClient.updateInventory(101L, 1000)).thenReturn(false);
        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        OrderResponse response = orderService.createOrder(request);

        assertNotNull(response);
        assertEquals("FAILED", response.getStatus());
        verify(inventoryClient, times(1)).updateInventory(101L, 1000);
        verify(orderRepository, times(1)).save(any(Order.class));
    }
}
