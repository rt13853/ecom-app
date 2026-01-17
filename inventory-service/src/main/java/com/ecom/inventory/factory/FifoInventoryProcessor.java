package com.ecom.inventory.factory;

import com.ecom.inventory.entity.InventoryBatch;
import com.ecom.inventory.repository.InventoryBatchRepository;

import java.util.List;

public class FifoInventoryProcessor implements InventoryProcessor {

    private final InventoryBatchRepository repository;

    public FifoInventoryProcessor(InventoryBatchRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean canProcess(Long productId, Integer quantity) {
        List<InventoryBatch> batches = repository.findByProductIdOrderByExpiryDateAsc(productId);
        int totalAvailable = batches.stream()
                .mapToInt(InventoryBatch::getQuantity)
                .sum();
        return totalAvailable >= quantity;
    }

    @Override
    public void processUpdate(Long productId, Integer quantity) {
        List<InventoryBatch> batches = repository.findByProductIdOrderByExpiryDateAsc(productId);
        int left = quantity;

        for (InventoryBatch batch : batches) {
            if (left <= 0) break;

            if (batch.getQuantity() >= left) {
                batch.setQuantity(batch.getQuantity() - left);
                left = 0;
            } else {
                left -= batch.getQuantity();
                batch.setQuantity(0);
            }
            repository.save(batch);
        }
    }
}
