package com.vendingmachine.payment.controller;

import com.vendingmachine.payment.dto.PaymentRequest;
import com.vendingmachine.payment.dto.PaymentResponse;
import com.vendingmachine.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Scanner;

@RestController
@RequestMapping("/api/v1/payment")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @PostMapping("/process")
    public ResponseEntity<PaymentResponse> processPayment(@Valid @RequestBody PaymentRequest request) {
        try {
            PaymentResponse response = paymentService.processPayment(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            PaymentResponse errorResponse = new PaymentResponse();
            errorResponse.setSuccess(false);
            errorResponse.setMessage("Payment processing failed: " + e.getMessage());
            errorResponse.setPaymentId(null);
            errorResponse.setOrderId(null);
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    @GetMapping("/status/{paymentId}")
    public ResponseEntity<PaymentResponse> getPaymentStatus(@PathVariable String paymentId) {
        try {
            PaymentResponse response = paymentService.getPaymentStatus(paymentId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            PaymentResponse errorResponse = new PaymentResponse();
            errorResponse.setSuccess(false);
            errorResponse.setMessage("Failed to get payment status: " + e.getMessage());
            errorResponse.setPaymentId(paymentId);
            errorResponse.setOrderId(null);
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    @PostMapping("/simulate-error")
    public ResponseEntity<String> simulateError(@RequestParam String errorType) {
        return ResponseEntity.ok("Error simulation enabled: " + errorType);
    }
}
