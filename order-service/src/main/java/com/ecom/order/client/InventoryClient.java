package com.ecom.order.client;

import com.ecom.order.dto.UpdateInventoryRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class InventoryClient {

    private final RestTemplate restTemplate;
    private final String inventoryServiceUrl;

    public InventoryClient(RestTemplate restTemplate, 
                          @Value("${inventory.service.url}") String inventoryServiceUrl) {
        this.restTemplate = restTemplate;
        this.inventoryServiceUrl = inventoryServiceUrl;
    }

    public boolean updateInventory(Long productId, Integer quantity) {
        try {
            UpdateInventoryRequest request = new UpdateInventoryRequest(productId, quantity);
            ResponseEntity<String> resp = restTemplate.postForEntity(
                    inventoryServiceUrl + "/inventory/update",
                    request,
                    String.class
            );
            return resp.getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            return false;
        }
    }
}
