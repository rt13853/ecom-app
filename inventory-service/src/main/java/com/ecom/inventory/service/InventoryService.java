package com.ecom.inventory.service;

import com.ecom.inventory.dto.BatchResponse;
import com.ecom.inventory.dto.UpdateInventoryRequest;
import com.ecom.inventory.entity.InventoryBatch;
import com.ecom.inventory.factory.InventoryProcessor;
import com.ecom.inventory.factory.InventoryProcessorFactory;
import com.ecom.inventory.repository.InventoryBatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryService {

    private final InventoryBatchRepository repository;
    private final InventoryProcessorFactory processorFactory;

    public InventoryService(InventoryBatchRepository repository, InventoryProcessorFactory processorFactory) {
        this.repository = repository;
        this.processorFactory = processorFactory;
    }

    public List<BatchResponse> getInventoryByProduct(Long productId) {
        List<InventoryBatch> batches = repository.findByProductIdOrderByExpiryDateAsc(productId);
        return batches.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public boolean updateInventory(UpdateInventoryRequest request) {
        InventoryProcessor processor = processorFactory.getProcessor("FIFO");
        
        if (!processor.canProcess(request.getProductId(), request.getQuantity())) {
            return false;
        }
        
        processor.processUpdate(request.getProductId(), request.getQuantity());
        return true;
    }

    private BatchResponse toResponse(InventoryBatch batch) {
        return new BatchResponse(
                batch.getBatchId(),
                batch.getProductId(),
                batch.getProductName(),
                batch.getQuantity(),
                batch.getExpiryDate()
        );
    }
}
