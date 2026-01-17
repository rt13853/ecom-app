package com.ecom.inventory.service;

import com.ecom.inventory.dto.BatchResponse;
import com.ecom.inventory.dto.UpdateInventoryRequest;
import com.ecom.inventory.entity.InventoryBatch;
import com.ecom.inventory.factory.InventoryProcessorFactory;
import com.ecom.inventory.repository.InventoryBatchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InventoryServiceTest {

    @Mock
    private InventoryBatchRepository repository;

    @Mock
    private InventoryProcessorFactory processorFactory;

    private InventoryService inventoryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        inventoryService = new InventoryService(repository, processorFactory);
    }

    @Test
    void testGetInventoryByProduct() {
        Long productId = 101L;
        InventoryBatch batch1 = new InventoryBatch(productId, "Laptop", 50, LocalDate.of(2026, 3, 15));
        InventoryBatch batch2 = new InventoryBatch(productId, "Laptop", 30, LocalDate.of(2026, 6, 30));
        
        when(repository.findByProductIdOrderByExpiryDateAsc(productId))
                .thenReturn(Arrays.asList(batch1, batch2));

        List<BatchResponse> result = inventoryService.getInventoryByProduct(productId);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(productId, result.get(0).getProductId());
        verify(repository, times(1)).findByProductIdOrderByExpiryDateAsc(productId);
    }

    @Test
    void testGetInventoryByProduct_EmptyResult() {
        Long productId = 999L;
        when(repository.findByProductIdOrderByExpiryDateAsc(productId))
                .thenReturn(Arrays.asList());

        List<BatchResponse> result = inventoryService.getInventoryByProduct(productId);

        assertNotNull(result);
        assertEquals(0, result.size());
    }
}
