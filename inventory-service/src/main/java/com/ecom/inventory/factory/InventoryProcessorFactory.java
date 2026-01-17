package com.ecom.inventory.factory;

import com.ecom.inventory.repository.InventoryBatchRepository;
import org.springframework.stereotype.Component;

@Component
public class InventoryProcessorFactory {

    private final InventoryBatchRepository repository;

    public InventoryProcessorFactory(InventoryBatchRepository repository) {
        this.repository = repository;
    }

    public InventoryProcessor getProcessor(String type) {
        if ("FIFO".equalsIgnoreCase(type)) {
            return new FifoInventoryProcessor(repository);
        }
        return new FifoInventoryProcessor(repository);
    }
}
