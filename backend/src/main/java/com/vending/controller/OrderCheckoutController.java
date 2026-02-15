package com.vending.controller;

import com.vending.dto.ApiResponse;
import com.vending.dto.OrderCheckoutRequest;
import com.vending.dto.OrderResponseDto;
import com.vending.dto.PaymentResponseDto;
import com.vending.service.OrderCheckoutService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/checkout")
@Tag(name = "Order Checkout", description = "APIs for order checkout process")
@Validated
public class OrderCheckoutController {

    private final OrderCheckoutService orderCheckoutService;

    public OrderCheckoutController(OrderCheckoutService orderCheckoutService) {
        this.orderCheckoutService = orderCheckoutService;
    }

    @PostMapping("/order")
    @Operation(summary = "Create order from cart checkout", description = "Creates order from cart and initiates payment. Works for both guest and registered users.")
    public ResponseEntity<ApiResponse<OrderResponseDto>> checkoutOrder(
            @Valid @RequestBody OrderCheckoutRequest request) {
        
        try {
            OrderResponseDto response = orderCheckoutService.createOrderFromCart(request);
            if (response.getOrderId() != null) {
                return ResponseEntity.ok(ApiResponse.success(response, "Order created successfully"));
            } else {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error(response.getMessage(), "ORDER_CHECKOUT_FAILED"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Order checkout failed: " + e.getMessage(), "INTERNAL_ERROR"));
        }
    }

    @PostMapping("/order/{orderId}/payment")
    @Operation(summary = "Initiate payment for order", description = "Initiates payment for a created order")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> initiatePayment(
            @Parameter(description = "Order ID", required = true)
            @PathVariable 
            @NotNull(message = "Order ID is required")
            Integer orderId,
            @Valid @RequestBody OrderCheckoutRequest request) {
        
        try {
            PaymentResponseDto response = orderCheckoutService.initiatePayment(orderId, request);
            if (response.getPaymentId() != null) {
                return ResponseEntity.ok(ApiResponse.success(response, "Payment initiated successfully"));
            } else {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error(response.getMessage(), "PAYMENT_INITIATION_FAILED"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Payment initiation failed: " + e.getMessage(), "INTERNAL_ERROR"));
        }
    }

    @GetMapping("/order/{orderId}/status")
    @Operation(summary = "Get order status", description = "Retrieves current status of an order")
    public ResponseEntity<ApiResponse<OrderResponseDto>> getOrderStatus(
            @Parameter(description = "Order ID", required = true)
            @PathVariable 
            @NotNull(message = "Order ID is required")
            Integer orderId) {
        
        try {
            OrderResponseDto response = orderCheckoutService.getOrderStatus(orderId);
            if (response.getOrderId() != null) {
                return ResponseEntity.ok(ApiResponse.success(response, "Order status retrieved successfully"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error(response.getMessage(), "ORDER_NOT_FOUND"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to get order status: " + e.getMessage(), "INTERNAL_ERROR"));
        }
    }
}
