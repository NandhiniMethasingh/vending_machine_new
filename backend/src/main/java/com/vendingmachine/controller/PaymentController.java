package com.vendingmachine.controller;

import com.vendingmachine.dto.PaymentInitiateRequest;
import com.vendingmachine.dto.PaymentInitiateResponse;
import com.vendingmachine.dto.PaymentVerifyResponse;
import com.vendingmachine.dto.PaymentFinalizeRequest;
import com.vendingmachine.dto.RefundRequest;
import com.vendingmachine.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payment")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @PostMapping("/initiate")
    public ResponseEntity<PaymentInitiateResponse> initiatePayment(@Valid @RequestBody PaymentInitiateRequest request) {
        try {
            PaymentInitiateResponse response = paymentService.initiatePayment(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Invalid session") || 
                e.getMessage().equals("Cart not found") ||
                e.getMessage().equals("Duplicate payment request")) {
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @GetMapping("/verify/{paymentId}")
    public ResponseEntity<PaymentVerifyResponse> verifyPayment(@PathVariable String paymentId) {
        try {
            PaymentVerifyResponse response = paymentService.verifyPayment(paymentId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Payment not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @PostMapping("/finalize")
    public ResponseEntity<Void> finalizePayment(@Valid @RequestBody PaymentFinalizeRequest request) {
        try {
            paymentService.finalizePayment(request);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Payment not found") || 
                e.getMessage().equals("Invalid payment status")) {
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @PostMapping("/refund")
    public ResponseEntity<Void> processRefund(@Valid @RequestBody RefundRequest request) {
        try {
            paymentService.processRefund(request);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Payment not found") || 
                e.getMessage().equals("Refund not allowed")) {
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @GetMapping("/status/{paymentId}")
    public ResponseEntity<PaymentVerifyResponse> getPaymentStatus(@PathVariable String paymentId) {
        try {
            PaymentVerifyResponse response = paymentService.verifyPayment(paymentId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Payment not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @PostMapping("/retry/{paymentId}")
    public ResponseEntity<PaymentVerifyResponse> retryPayment(@PathVariable String paymentId) {
        try {
            PaymentVerifyResponse response = paymentService.retryPayment(paymentId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Payment not found") || 
                e.getMessage().equals("Retry not allowed")) {
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity.internalServerError().build();
        }
    }
}
