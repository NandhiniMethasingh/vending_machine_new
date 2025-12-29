package com.vendingmachine.controller;

import com.vendingmachine.dto.AddToCartRequest;
import com.vendingmachine.dto.CartResponse;
import com.vendingmachine.service.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @PostMapping("/add")
    public ResponseEntity<CartResponse> addToCart(@Valid @RequestBody AddToCartRequest request) {
        try {
            CartResponse response = cartService.addToCart(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Invalid session")) {
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @GetMapping("/session/{sessionId}")
    public ResponseEntity<CartResponse> getCartBySession(@PathVariable String sessionId) {
        try {
            CartResponse response = cartService.getCartBySession(sessionId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Invalid session")) {
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @DeleteMapping("/{cartId}/item/{itemId}")
    public ResponseEntity<Void> removeFromCart(@PathVariable Integer cartId, @PathVariable Integer itemId) {
        try {
            cartService.removeFromCart(cartId, itemId);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{cartId}/clear")
    public ResponseEntity<Void> clearCart(@PathVariable Integer cartId) {
        try {
            cartService.clearCart(cartId);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
