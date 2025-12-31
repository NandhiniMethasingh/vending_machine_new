package com.gateway.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProxyController {

    @Autowired
    private RestTemplate restTemplate;

    // Simple proxy to backend vending machine service
    @RequestMapping(value = "/backend/**", method = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
    public ResponseEntity<?> proxyToBackend(@RequestBody(required = false) String body, 
                                          HttpServletRequest request) {
        try {
            String backendUrl = "http://localhost:8080";
            String requestPath = request.getRequestURI();
            
            // Remove /api/backend prefix
            String path = requestPath.replace("/api/backend", "");
            String targetUrl = backendUrl + path;
            
            // Get query string
            String queryString = request.getQueryString();
            if (queryString != null) {
                targetUrl += "?" + queryString;
            }
            
            // Create headers
            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            java.util.Enumeration<String> headerNames = request.getHeaderNames();
            while (headerNames.hasMoreElements()) {
                String headerName = headerNames.nextElement();
                headers.add(headerName, request.getHeader(headerName));
            }
            
            // Determine HTTP method
            HttpMethod method = HttpMethod.valueOf(request.getMethod());
            
            // Forward the request
            org.springframework.http.HttpEntity<String> entity = new org.springframework.http.HttpEntity<>(body, headers);
            ResponseEntity<?> response = restTemplate.exchange(targetUrl, method, entity, Object.class);
            
            return response;
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "error", "Proxy error",
                "message", e.getMessage()
            ));
        }
    }
}
