package com.vending.controller;

import com.vending.dto.ApiResponse;
import com.vending.dto.DispenseRequestDto;
import com.vending.dto.DispenseResponseDto;
import com.vending.service.DispenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/dispense")
@Validated
@Tag(name = "Item Dispensing", description = "Item dispensing endpoints for vending machines")
public class DispenseController {
    
    @Autowired
    private DispenseService dispenseService;
    
    @PostMapping("/vend")
    @Operation(summary = "Dispense items from vending machine", description = "Processes item dispensing request and sends command to machine via WebSocket")
    public ResponseEntity<ApiResponse<DispenseResponseDto>> dispenseItems(
            @Parameter(description = "Dispense request containing order and machine details", required = true)
            @Valid @RequestBody DispenseRequestDto request) {
        
        DispenseResponseDto response = dispenseService.processDispense(request);
        
        if ("DISPENSE_INITIATED".equals(response.getStatus())) {
            return ResponseEntity.ok(ApiResponse.success(response, "Dispense command sent successfully"));
        } else if ("ERROR".equals(response.getStatus())) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "DISPENSE_FAILED"));
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error(response.getMessage(), "DISPENSE_ERROR"));
        }
    }
    
    @GetMapping("/status/{orderId}")
    @Operation(summary = "Check dispense status", description = "Check the status of item dispensing for an order")
    public ResponseEntity<ApiResponse<String>> checkDispenseStatus(
            @Parameter(description = "Order ID", required = true, example = "1")
            @PathVariable Integer orderId) {
        
        // This is a placeholder for future implementation
        // You can implement status checking logic based on your requirements
        return ResponseEntity.ok(ApiResponse.success("Dispense status check not yet implemented", "OK"));
    }
}
