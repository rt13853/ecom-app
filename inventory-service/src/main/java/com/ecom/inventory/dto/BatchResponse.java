package com.ecom.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BatchResponse {
    
    private Long batchId;
    private Long productId;
    private String productName;
    private Integer quantity;
    private LocalDate expiryDate;
}
