package com.ecom.inventory.factory;

import com.ecom.inventory.entity.InventoryBatch;

import java.util.List;

public interface InventoryProcessor {
    
    boolean canProcess(Long productId, Integer quantity);
    
    void processUpdate(Long productId, Integer quantity);
}
