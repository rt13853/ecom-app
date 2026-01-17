package com.ecom.order;

import com.ecom.order.dto.OrderRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderServiceIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testCreateOrder() {
        String url = "http://localhost:" + port + "/order";
        OrderRequest request = new OrderRequest(101L, 5);
        
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        
        assertNotNull(response);
        assertNotNull(response.getBody());
    }
}
