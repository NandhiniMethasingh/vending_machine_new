package com.vending.controller;

import com.vending.dto.*;
import com.vending.service.CartReadService;
import com.vending.service.CartWriteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/cart")
@Tag(name = "Cart Management", description = "Cart management endpoints")
public class CartController {

    @Autowired
    private CartReadService cartReadService;

    @Autowired
    private CartWriteService cartWriteService;

    @PostMapping("/create")
    @Operation(summary = "Create cart", description = "Creates new cart for guest or logged-in user")
    public ResponseEntity<ApiResponse<CartResponseDto>> createCart(@RequestBody CartCreateRequest request) {
        CartResponseDto response = cartWriteService.createCart(request);
        if (response.getCartId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Cart created successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "CART_CREATE_FAILED"));
        }
    }

    @GetMapping
    @Operation(summary = "Get cart", description = "Retrieves cart by session or user ID")
    public ResponseEntity<ApiResponse<CartResponseDto>> getCart(
            @RequestParam(required = false) String sessionId,
            @RequestParam(required = false) Integer userId,
            @RequestParam(required = false) Integer vmMchId) {
        
        CartResponseDto response;
        if (vmMchId != null) {
            response = cartReadService.getCartBySessionAndMachine(sessionId, vmMchId);
        } else {
            response = cartReadService.getCartBySession(sessionId);
        }
        
        if (response.getCartId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Cart retrieved successfully"));
        } else {
            return ResponseEntity.ok(ApiResponse.success(response, response.getMessage()));
        }
    }

    @PostMapping("/items")
    @Operation(summary = "Add/update cart items", description = "Adds or updates multiple items in cart")
    public ResponseEntity<ApiResponse<CartResponseDto>> updateCartItems(@RequestBody CartUpdateRequest request) {
        CartResponseDto response = cartWriteService.updateCartItems(request);
        if (response.getCartId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Cart updated successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "CART_UPDATE_FAILED"));
        }
    }

    @DeleteMapping("/items")
    @Operation(summary = "Remove cart items", description = "Removes multiple items from cart")
    public ResponseEntity<ApiResponse<CartResponseDto>> deleteCartItems(@RequestBody CartDeleteRequest request) {
        CartResponseDto response = cartWriteService.deleteCartItems(request);
        if (response.getCartId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Items removed successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "CART_DELETE_FAILED"));
        }
    }

    @PostMapping("/checkout")
    @Operation(summary = "Checkout cart", description = "Converts cart to order and initiates payment")
    public ResponseEntity<ApiResponse<String>> checkout(@RequestBody CheckoutRequest request) {
        ApiResponse<String> response = cartWriteService.checkout(request);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    
    @PutMapping("/status")
    @Operation(summary = "Update cart status", description = "Updates cart status using session ID")
    public ResponseEntity<ApiResponse<String>> updateCartStatus(
            @RequestBody CartStatusUpdateRequest request) {

        boolean updated = cartWriteService.updateCartStatus(request);

        if (updated) {
            return ResponseEntity.ok(
                ApiResponse.success("Cart status updated", "SUCCESS")
            );
        } else {
            return ResponseEntity.badRequest().body(
                ApiResponse.error("Active cart not found", "CART_NOT_FOUND")
            );
        }
    }

}
