package com.ecom.inventory.controller;

import com.ecom.inventory.dto.BatchResponse;
import com.ecom.inventory.dto.UpdateInventoryRequest;
import com.ecom.inventory.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@Tag(name = "Inventory", description = "Inventory endpoints")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    @Operation(summary = "Get batches by product", description = "Gets batches sorted by expiry")
    public ResponseEntity<List<BatchResponse>> getInventory(@PathVariable Long productId) {
        List<BatchResponse> batches = inventoryService.getInventoryByProduct(productId);
        return ResponseEntity.ok(batches);
    }

    @PostMapping("/update")
    @Operation(summary = "Update inventory", description = "Deduct qty using FIFO")
    public ResponseEntity<String> updateInventory(@RequestBody UpdateInventoryRequest request) {
        boolean updated = inventoryService.updateInventory(request);
        if (updated) {
            return ResponseEntity.ok("Updated");
        }
        return ResponseEntity.badRequest().body("Not enough stock");
    }
}
