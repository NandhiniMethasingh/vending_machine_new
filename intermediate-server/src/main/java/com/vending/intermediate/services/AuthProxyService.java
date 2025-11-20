package com.vending.intermediate.services;

import com.vending.intermediate.dto.AuthResponseDTO;
import com.vending.intermediate.dto.LoginRequestDTO;
import com.vending.intermediate.dto.RegisterRequestDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AuthProxyService {

    private static final Logger logger = LoggerFactory.getLogger(AuthProxyService.class);

    private final RestTemplate restTemplate;
    private final String backendBaseUrl;

    public AuthProxyService(RestTemplate restTemplate,
                            @Value("${backend.base-url:http://localhost:8080}") String backendBaseUrl) {
        this.restTemplate = restTemplate;
        this.backendBaseUrl = backendBaseUrl;
    }

    public AuthResponseDTO register(RegisterRequestDTO request) {
        String url = backendBaseUrl + "/api/v1/auth/register";
        logger.info("Forwarding registration request to: {}", url);
        logger.info("Registration request data: name={}, email={}, password length={}", request.getName(), request.getEmail(), request.getPassword() != null ? request.getPassword().length() : 0);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<RegisterRequestDTO> entity = new HttpEntity<>(request, headers);
        logger.info("Sending HTTP entity with headers: {}", headers);
        ResponseEntity<AuthResponseDTO> response = restTemplate.postForEntity(url, entity, AuthResponseDTO.class);
        logger.info("Received response with status: {}", response.getStatusCode());
        return response.getBody();
    }

    public AuthResponseDTO login(LoginRequestDTO request) {
        String url = backendBaseUrl + "/api/v1/auth/login";
        logger.info("Forwarding login request to: {}", url);
        logger.info("Login request data: email={}, password length={}", request.getEmail(), request.getPassword() != null ? request.getPassword().length() : 0);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<LoginRequestDTO> entity = new HttpEntity<>(request, headers);
        logger.info("Sending HTTP entity with headers: {}", headers);
        ResponseEntity<AuthResponseDTO> response = restTemplate.postForEntity(url, entity, AuthResponseDTO.class);
        logger.info("Received response with status: {}", response.getStatusCode());
        return response.getBody();
    }
}
