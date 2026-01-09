package com.vending.controller;

import com.vending.dto.*;
import com.vending.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@Tag(name = "Cart Management", description = "Cart management endpoints")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/create")
    @Operation(summary = "Create cart", description = "Creates new cart for guest or logged-in user")
    public ResponseEntity<ApiResponse<CartResponse>> createCart(@RequestBody CartCreateRequest request) {
        CartResponse response = cartService.createCart(request);
        if (response.getCartId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Cart created successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "CART_CREATE_FAILED"));
        }
    }

    @GetMapping
    @Operation(summary = "Get cart", description = "Retrieves cart by session or user ID")
    public ResponseEntity<ApiResponse<CartResponse>> getCart(
            @RequestParam(required = false) String sessionId,
            @RequestParam(required = false) Integer userId) {
        
        CartResponse response = cartService.getCart(sessionId, userId);
        if (response.getCartId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Cart retrieved successfully"));
        } else {
            return ResponseEntity.ok(ApiResponse.success(response, response.getMessage()));
        }
    }

    @PostMapping("/items")
    @Operation(summary = "Add/update cart items", description = "Adds or updates multiple items in cart")
    public ResponseEntity<ApiResponse<CartResponse>> updateCartItems(@RequestBody CartUpdateRequest request) {
        CartResponse response = cartService.updateCartItems(request);
        if (response.getCartId() != null) {
            return ResponseEntity.ok(ApiResponse.success(response, "Cart updated successfully"));
        } else {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(response.getMessage(), "CART_UPDATE_FAILED"));
        }
    }

    @DeleteMapping("/items")
    @Operation(summary = "Remove cart items", description = "Removes multiple items from cart")
    public ResponseEntity<ApiResponse<CartResponse>> deleteCartItems(@RequestBody CartDeleteRequest request) {
        CartResponse response = cartService.deleteCartItems(request);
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
        ApiResponse<String> response = cartService.checkout(request);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
}
