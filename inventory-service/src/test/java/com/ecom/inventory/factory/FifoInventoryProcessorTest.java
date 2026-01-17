package com.ecom.inventory.factory;

import com.ecom.inventory.entity.InventoryBatch;
import com.ecom.inventory.repository.InventoryBatchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FifoInventoryProcessorTest {

    @Mock
    private InventoryBatchRepository repository;

    private FifoInventoryProcessor processor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        processor = new FifoInventoryProcessor(repository);
    }

    @Test
    void testCanProcess_SufficientInventory() {
        Long productId = 101L;
        InventoryBatch batch1 = new InventoryBatch(productId, "Laptop", 50, LocalDate.of(2026, 3, 15));
        InventoryBatch batch2 = new InventoryBatch(productId, "Laptop", 30, LocalDate.of(2026, 6, 30));
        
        when(repository.findByProductIdOrderByExpiryDateAsc(productId))
                .thenReturn(Arrays.asList(batch1, batch2));

        boolean result = processor.canProcess(productId, 70);

        assertTrue(result);
    }

    @Test
    void testCanProcess_InsufficientInventory() {
        Long productId = 101L;
        InventoryBatch batch = new InventoryBatch(productId, "Laptop", 50, LocalDate.of(2026, 3, 15));
        
        when(repository.findByProductIdOrderByExpiryDateAsc(productId))
                .thenReturn(Arrays.asList(batch));

        boolean result = processor.canProcess(productId, 100);

        assertFalse(result);
    }

    @Test
    void testProcessUpdate_SingleBatch() {
        Long productId = 101L;
        InventoryBatch batch = new InventoryBatch(productId, "Laptop", 50, LocalDate.of(2026, 3, 15));
        batch.setBatchId(1L);
        
        when(repository.findByProductIdOrderByExpiryDateAsc(productId))
                .thenReturn(Arrays.asList(batch));

        processor.processUpdate(productId, 20);

        assertEquals(30, batch.getQuantity());
        verify(repository, times(1)).save(batch);
    }
}
