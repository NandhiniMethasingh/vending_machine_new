package com.vending.controller;

import com.vending.dto.*;
import com.vending.service.OrderReadService;
import com.vending.service.OrderWriteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@Validated
@Tag(name = "Order Management", description = "Order management endpoints")
public class OrderController {
    
    @Autowired
    private OrderReadService orderReadService;
    
    @Autowired
    private OrderWriteService orderWriteService;

    @PostMapping("/create")
    @Operation(summary = "Create order", description = "Creates a new order from cart")
    public ResponseEntity<ApiResponse<OrderResponseDto>> createOrder(@RequestBody OrderCreateRequest request) {
        OrderResponseDto response = orderWriteService.createOrder(request);
        if (response.getOrderId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Order created successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "ORDER_CREATE_FAILED"));
        }
    }

    @GetMapping("/{orderId}")
    @Operation(summary = "Get order by ID", description = "Retrieves order details by order ID")
    public ResponseEntity<ApiResponse<OrderResponseDto>> getOrderById(
            @Parameter(description = "Order ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Order ID is required")
            @Min(value = 1, message = "Order ID must be positive")
            Integer orderId) {
        
        OrderResponseDto response = orderReadService.getOrderById(orderId);
        if (response.getOrderId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Order retrieved successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(response.getMessage(), "ORDER_NOT_FOUND"));
        }
    }

    @GetMapping("/session/{sessionId}")
    @Operation(summary = "Get orders by session", description = "Retrieves all orders for a session")
    public ResponseEntity<ApiResponse<List<OrderResponseDto>>> getOrdersBySession(
            @Parameter(description = "Session ID", required = true, example = "session-123")
            @PathVariable 
            @NotNull(message = "Session ID is required")
            String sessionId) {
        
        List<OrderResponseDto> orders = orderReadService.getOrdersBySession(sessionId);
        return ResponseEntity.ok(ApiResponse.success(orders, "Orders retrieved successfully"));
    }

    @GetMapping("/machine/{vmMchId}")
    @Operation(summary = "Get orders by machine", description = "Retrieves all orders for a vending machine")
    public ResponseEntity<ApiResponse<List<OrderResponseDto>>> getOrdersByMachine(
            @Parameter(description = "Vending machine ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Vending machine ID is required")
            @Min(value = 1, message = "Vending machine ID must be positive")
            Integer vmMchId) {
        
        List<OrderResponseDto> orders = orderReadService.getOrdersByMachine(vmMchId);
        return ResponseEntity.ok(ApiResponse.success(orders, "Orders retrieved successfully"));
    }

    @GetMapping("/payment/{paymentReference}")
    @Operation(summary = "Get order by payment reference", description = "Retrieves order by payment reference")
    public ResponseEntity<ApiResponse<OrderResponseDto>> getOrderByPaymentReference(
            @Parameter(description = "Payment reference", required = true, example = "PAY-12345")
            @PathVariable 
            @NotNull(message = "Payment reference is required")
            String paymentReference) {
        
        OrderResponseDto response = orderReadService.getOrderByPaymentReference(paymentReference);
        if (response.getOrderId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Order retrieved successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(response.getMessage(), "ORDER_NOT_FOUND"));
        }
    }

    @PutMapping("/{orderId}/status")
    @Operation(summary = "Update order status", description = "Updates the status of an order")
    public ResponseEntity<ApiResponse<OrderResponseDto>> updateOrderStatus(
            @Parameter(description = "Order ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Order ID is required")
            @Min(value = 1, message = "Order ID must be positive")
            Integer orderId,
            @Parameter(description = "New status", required = true, example = "2")
            @RequestParam 
            @NotNull(message = "Status is required")
            Integer status) {
        
        OrderResponseDto response = orderWriteService.updateOrderStatus(orderId, status);
        if (response.getOrderId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Order status updated successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "ORDER_STATUS_UPDATE_FAILED"));
        }
    }

    @PutMapping("/{orderId}/payment-status")
    @Operation(summary = "Update order payment status", description = "Updates the payment status of an order")
    public ResponseEntity<ApiResponse<OrderResponseDto>> updateOrderPaidStatus(
            @Parameter(description = "Order ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Order ID is required")
            @Min(value = 1, message = "Order ID must be positive")
            Integer orderId,
            @Parameter(description = "Payment status", required = true, example = "1")
            @RequestParam 
            @NotNull(message = "Payment status is required")
            Integer paidStatus,
            @Parameter(description = "Payment reference", required = false, example = "PAY-12345")
            @RequestParam(required = false) 
            String paymentReference) {
        
        OrderResponseDto response = orderWriteService.updatePaidStatus(orderId, paidStatus, paymentReference);
        if (response.getOrderId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Order payment status updated successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "ORDER_PAYMENT_STATUS_UPDATE_FAILED"));
        }
    }

    @DeleteMapping("/{orderId}")
    @Operation(summary = "Delete order", description = "Deletes an order (soft delete)")
    public ResponseEntity<ApiResponse<String>> deleteOrder(
            @Parameter(description = "Order ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Order ID is required")
            @Min(value = 1, message = "Order ID must be positive")
            Integer orderId) {
        
        boolean deleted = orderWriteService.deleteOrder(orderId);
        if (deleted) {
            return ResponseEntity.ok(ApiResponse.success("Order deleted successfully", "OK"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Order not found", "ORDER_NOT_FOUND"));
        }
    }
}
