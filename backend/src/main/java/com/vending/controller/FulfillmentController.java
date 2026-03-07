package com.vending.controller;

import com.vending.dto.ApiResponse;
import com.vending.entity.Order;
import com.vending.repository.OrderRepository;
import com.vending.service.FulfillmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/fulfillment")
@Tag(name = "Fulfillment Management", description = "Handles order fulfillment operations")
public class FulfillmentController {

    private final FulfillmentService fulfillmentService;
    private final OrderRepository orderRepository;

    public FulfillmentController(FulfillmentService fulfillmentService,
                                 OrderRepository orderRepository) {
        this.fulfillmentService = fulfillmentService;
        this.orderRepository = orderRepository;
    }

    @PostMapping("/create/{orderId}")
    @Operation(
        summary = "Create fulfillment for order",
        description = "Creates fulfillment and fulfillment items for a given order"
    )
    public ResponseEntity<ApiResponse<String>> createFulfillment(
            @Parameter(description = "Order ID", required = true, example = "101")
            @PathVariable
            @NotNull
            @Min(1)
            Integer orderId) {

        try {

            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> 
                        new RuntimeException("Order not found with ID: " + orderId)
                    );

            fulfillmentService.createFulfillmentForOrder(order);

            return ResponseEntity.ok(
                    ApiResponse.success("Fulfillment created successfully", "SUCCESS")
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest().body(
                    ApiResponse.error("Fulfillment creation failed: " + e.getMessage(), "FULFILLMENT_FAILED")
            );
        }
    }
}