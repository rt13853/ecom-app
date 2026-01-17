package com.ecom.order.client;

import com.ecom.order.dto.UpdateInventoryRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class InventoryClientTest {

    @Mock
    private RestTemplate restTemplate;

    private InventoryClient inventoryClient;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        inventoryClient = new InventoryClient(restTemplate, "http://localhost:8081");
    }

    @Test
    void testUpdateInventory_Success() {
        ResponseEntity<String> response = new ResponseEntity<>("Success", HttpStatus.OK);
        when(restTemplate.postForEntity(anyString(), any(UpdateInventoryRequest.class), eq(String.class)))
                .thenReturn(response);

        boolean result = inventoryClient.updateInventory(101L, 10);

        assertTrue(result);
        verify(restTemplate, times(1)).postForEntity(anyString(), any(UpdateInventoryRequest.class), eq(String.class));
    }

    @Test
    void testUpdateInventory_Failure() {
        when(restTemplate.postForEntity(anyString(), any(UpdateInventoryRequest.class), eq(String.class)))
                .thenThrow(new RestClientException("Connection failed"));

        boolean result = inventoryClient.updateInventory(101L, 10);

        assertFalse(result);
    }
}
