package com.vending.controller;

import com.vending.dto.ApiResponse;
import com.vending.dto.VendingDashboardResponse;
import com.vending.service.VendingDashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/dashboard")
@Validated
@Tag(name = "Vending Dashboard", description = "APIs for vending machine dashboard operations")
//@SecurityRequirement(name = "bearerAuth")
public class VendingDashboardController {
    
    private static final Logger logger = LoggerFactory.getLogger(VendingDashboardController.class);
    
    private final VendingDashboardService vendingDashboardService;
    
    @Autowired
    public VendingDashboardController(VendingDashboardService vendingDashboardService) {
        this.vendingDashboardService = vendingDashboardService;
    }
    
    @GetMapping("/machine/{machineId}")
    @Operation(summary = "Get vending machine items", description = "Retrieve all items with quantity and pricing for a specific vending machine")
    public ResponseEntity<ApiResponse<VendingDashboardResponse>> getVendingMachineItems(
            @Parameter(description = "Vending machine ID", required = true, example = "1")
            @PathVariable 
            @NotNull(message = "Machine ID is required")
            @Min(value = 1, message = "Machine ID must be positive")
            Integer machineId) {
        
        logger.info("Request received to get items for vending machine ID: {}", machineId);
        
        try {
            VendingDashboardResponse response = vendingDashboardService.getVendingDashboardItems(machineId);
            
            if (response.getItems().isEmpty()) {
                logger.info("No items found for vending machine ID: {}", machineId);
                return ResponseEntity.ok(ApiResponse.success(response, "No items found for this machine"));
            }
            
            logger.info("Successfully retrieved {} items for vending machine ID: {}", 
                       response.getItems().size(), machineId);
            return ResponseEntity.ok(ApiResponse.success(response, "Items retrieved successfully"));
            
        } catch (IllegalArgumentException e) {
            logger.warn("Invalid request for vending machine ID: {} - {}", machineId, e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage(), "INVALID_REQUEST"));
            
        } catch (Exception e) {
            logger.error("Error retrieving items for vending machine ID: {}", machineId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Internal server error", "INTERNAL_ERROR"));
        }
    }
    
    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Check if the dashboard service is running")
    @SecurityRequirement(name = "")
    public ResponseEntity<ApiResponse<String>> healthCheck() {
        return ResponseEntity.ok(ApiResponse.success("Dashboard service is running", "OK"));
    }
}
