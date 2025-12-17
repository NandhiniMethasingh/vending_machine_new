package com.gateway.server.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mock/backend")
@Slf4j
public class MockBackendController {

    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        log.info("MockBackend: Received request to /hello");
        return ResponseEntity.ok("Hello from Backend");
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        log.info("MockBackend: Received request to /test");
        return ResponseEntity.ok("Test response from Mock Backend");
    }

    @GetMapping("/status")
    public ResponseEntity<Object> status() {
        log.info("MockBackend: Received request to /status");
        return ResponseEntity.ok(new StatusResponse("OK", "Mock Backend is running"));
    }

    @PostMapping("/echo")
    public ResponseEntity<Object> echo(@RequestBody Object body) {
        log.info("MockBackend: Echo request received: {}", body);
        return ResponseEntity.ok(new EchoResponse(body, System.currentTimeMillis()));
    }

    // Response DTOs
    public static class StatusResponse {
        public String status;
        public String message;
        
        public StatusResponse(String status, String message) {
            this.status = status;
            this.message = message;
        }
    }
    
    public static class EchoResponse {
        public Object echoed;
        public long timestamp;
        
        public EchoResponse(Object echoed, long timestamp) {
            this.echoed = echoed;
            this.timestamp = timestamp;
        }
    }
}
