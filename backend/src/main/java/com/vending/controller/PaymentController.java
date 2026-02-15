package com.vending.controller;

import com.vending.dto.*;
import com.vending.service.PaymentReadService;
import com.vending.service.PaymentWriteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
@Validated
@Tag(name = "Payment Management", description = "Payment management endpoints")
public class PaymentController {
    
    @Autowired
    private PaymentReadService paymentReadService;
    
    @Autowired
    private PaymentWriteService paymentWriteService;

    @PostMapping
    @Operation(summary = "Create payment", description = "Initiates a new payment")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> createPayment(@RequestBody PaymentCreateRequest request) {
        try {
            PaymentResponseDto response = paymentWriteService.createPayment(request);
            if (response.getPaymentId() != null) {
                return ResponseEntity.ok(ApiResponse.success(response, "Payment initiated successfully"));
            } else {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error(response.getMessage(), "PAYMENT_CREATE_FAILED"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(ApiResponse.error("Service temporarily unavailable: " + e.getMessage(), "SERVICE_UNAVAILABLE"));
        }
    }

    @GetMapping("/{paymentId}")
    @Operation(summary = "Get payment by ID", description = "Retrieves payment details by payment ID")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> getPaymentById(
            @Parameter(description = "Payment ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Payment ID is required")
            @Min(value = 1, message = "Payment ID must be positive")
            Integer paymentId) {
        
        PaymentResponseDto response = paymentReadService.getPaymentById(paymentId);
        if (response.getPaymentId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Payment retrieved successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(response.getMessage(), "PAYMENT_NOT_FOUND"));
        }
    }

    @GetMapping("/session/{sessionId}")
    @Operation(summary = "Get payments by session", description = "Retrieves all payments for a session")
    public ResponseEntity<ApiResponse<List<PaymentResponseDto>>> getPaymentsBySession(
            @Parameter(description = "Session ID", required = true, example = "session-123")
            @PathVariable 
            @NotNull(message = "Session ID is required")
            String sessionId) {
        
        List<PaymentResponseDto> payments = paymentReadService.getPaymentsBySession(sessionId);
        return ResponseEntity.ok(ApiResponse.success(payments, "Payments retrieved successfully"));
    }

    @GetMapping("/order/{orderId}")
    @Operation(summary = "Get payments by order", description = "Retrieves all payments for an order")
    public ResponseEntity<ApiResponse<List<PaymentResponseDto>>> getPaymentsByOrder(
            @Parameter(description = "Order ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Order ID is required")
            @Min(value = 1, message = "Order ID must be positive")
            Integer orderId) {
        
        List<PaymentResponseDto> payments = paymentReadService.getPaymentsByOrder(orderId);
        return ResponseEntity.ok(ApiResponse.success(payments, "Payments retrieved successfully"));
    }

    @GetMapping("/attempt/{attemptKey}")
    @Operation(summary = "Get payment by attempt key", description = "Retrieves payment by attempt key")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> getPaymentByAttemptKey(
            @Parameter(description = "Attempt key", required = true, example = "uuid-key-123")
            @PathVariable 
            @NotNull(message = "Attempt key is required")
            String attemptKey) {
        
        PaymentResponseDto response = paymentReadService.getPaymentByAttemptKey(attemptKey);
        if (response.getPaymentId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Payment retrieved successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(response.getMessage(), "PAYMENT_NOT_FOUND"));
        }
    }

    @GetMapping("/pending-retry")
    @Operation(summary = "Get pending retry payments", description = "Retrieves payments pending retry")
    public ResponseEntity<ApiResponse<List<PaymentResponseDto>>> getPendingRetryPayments() {
        List<PaymentResponseDto> payments = paymentReadService.getPendingRetryPayments();
        return ResponseEntity.ok(ApiResponse.success(payments, "Pending retry payments retrieved successfully"));
    }

    @PutMapping("/{paymentId}/status")
    @Operation(summary = "Update payment status", description = "Updates the status of a payment")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> updatePaymentStatus(
            @Parameter(description = "Payment ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Payment ID is required")
            @Min(value = 1, message = "Payment ID must be positive")
            Integer paymentId,
            @Parameter(description = "New status", required = true, example = "1")
            @RequestParam 
            @NotNull(message = "Status is required")
            Integer status,
            @Parameter(description = "Gateway payment ID", required = false, example = "gateway-123")
            @RequestParam(required = false) 
            String gatewayPaymentId,
            @Parameter(description = "Gateway response", required = false)
            @RequestParam(required = false) 
            String gatewayResponse,
            @Parameter(description = "Failure reason", required = false)
            @RequestParam(required = false) 
            String failureReason) {
        
        PaymentResponseDto response = paymentWriteService.updatePaymentStatus(
            paymentId, status, gatewayPaymentId, gatewayResponse, failureReason);
        
        if (response.getPaymentId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Payment status updated successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "PAYMENT_STATUS_UPDATE_FAILED"));
        }
    }

    @PostMapping("/{paymentId}/refund")
    @Operation(summary = "Process refund", description = "Processes a refund for a payment")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> processRefund(
            @Parameter(description = "Payment ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Payment ID is required")
            @Min(value = 1, message = "Payment ID must be positive")
            Integer paymentId,
            @Parameter(description = "Refund amount", required = true, example = "25.50")
            @RequestParam 
            @NotNull(message = "Refund amount is required")
            @DecimalMin(value = "0.01", message = "Refund amount must be positive")
            java.math.BigDecimal refundAmount,
            @Parameter(description = "Refund reference", required = false, example = "REF-123")
            @RequestParam(required = false) 
            String refundReference) {
        
        PaymentResponseDto response = paymentWriteService.processRefund(paymentId, refundAmount, refundReference);
        if (response.getPaymentId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Refund processed successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "REFUND_PROCESS_FAILED"));
        }
    }
}
