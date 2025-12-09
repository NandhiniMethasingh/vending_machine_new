package com.vending.intermediate.services;

import com.vending.intermediate.dtos.AddToCartRequestDTO;
import com.vending.intermediate.dtos.CheckoutRequestDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class VendingProxyService {

    private static final Logger logger = LoggerFactory.getLogger(VendingProxyService.class);

    private final RestTemplate restTemplate;
    private final String backendBaseUrl;

    public VendingProxyService(RestTemplate restTemplate,
                               @Value("${backend.base-url:http://localhost:8080}") String backendBaseUrl) {
        this.restTemplate = restTemplate;
        this.backendBaseUrl = backendBaseUrl;
    }

    public List<Map<String, Object>> getMachineInventory(String machineSecret) {
        String url = backendBaseUrl + "/api/v1/machines/" + machineSecret + "/inventory";
        logger.info("Forwarding inventory request to: {}", url);
        
        ResponseEntity<List> response = restTemplate.getForEntity(url, List.class);
        logger.info("Received inventory response with status: {}", response.getStatusCode());
        
        return response.getBody();
    }

    public Map<String, Object> getCart(String machineSecret, String authHeader) {
        String url = backendBaseUrl + "/api/v1/cart?machineSecret=" + machineSecret;
        logger.info("Forwarding get cart request to: {}", url);
        
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", authHeader);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        
        ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);
        logger.info("Received cart response with status: {}", response.getStatusCode());
        
        return response.getBody();
    }

    public Map<String, Object> addToCart(String machineSecret, AddToCartRequestDTO request, String authHeader) {
        String url = backendBaseUrl + "/api/v1/cart/add?machineSecret=" + machineSecret;
        logger.info("Forwarding add to cart request to: {}", url);
        
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", authHeader);
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<AddToCartRequestDTO> entity = new HttpEntity<>(request, headers);
        
        ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
        logger.info("Received add to cart response with status: {}", response.getStatusCode());
        
        return response.getBody();
    }

    public Map<String, Object> checkout(CheckoutRequestDTO request, String authHeader) {
        String url = backendBaseUrl + "/api/v1/checkout";
        logger.info("Forwarding checkout request to: {}", url);
        
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", authHeader);
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<CheckoutRequestDTO> entity = new HttpEntity<>(request, headers);
        
        ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
        logger.info("Received checkout response with status: {}", response.getStatusCode());
        
        return response.getBody();
    }

    public List<Map<String, Object>> getPendingDispenseInstructions(UUID machineId) {
        String url = backendBaseUrl + "/api/v1/dispense/machine/" + machineId + "/pending";
        logger.info("Forwarding dispense instructions request to: {}", url);
        
        ResponseEntity<List> response = restTemplate.getForEntity(url, List.class);
        logger.info("Received dispense instructions response with status: {}", response.getStatusCode());
        
        return response.getBody();
    }

    public void updateDispenseStatus(Map<String, Object> update) {
        String url = backendBaseUrl + "/api/v1/dispense/status";
        logger.info("Forwarding dispense status update to: {}", url);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(update, headers);
        
        ResponseEntity<Void> response = restTemplate.postForEntity(url, entity, Void.class);
        logger.info("Received dispense status update response with status: {}", response.getStatusCode());
    }
}
