package com.vending.controllers;

import com.vending.dto.*;
import com.vending.services.CartService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public ResponseEntity<CartDTO> getCart(
            @RequestParam String machineSecret,
            @AuthenticationPrincipal UserDetails userDetails) {
        
        UUID userId = UUID.fromString(userDetails.getUsername());
        CartDTO cart = cartService.getCart(userId, machineSecret);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/add")
    public ResponseEntity<CartDTO> addToCart(
            @RequestParam String machineSecret,
            @Valid @RequestBody AddToCartRequestDTO request,
            @AuthenticationPrincipal UserDetails userDetails) {
        
        UUID userId = UUID.fromString(userDetails.getUsername());
        CartDTO cart = cartService.addToCart(userId, machineSecret, request);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/{cartId}/items/{productId}")
    public ResponseEntity<CartDTO> removeFromCart(
            @PathVariable UUID cartId,
            @PathVariable UUID productId,
            @AuthenticationPrincipal UserDetails userDetails) {
        
        UUID userId = UUID.fromString(userDetails.getUsername());
        CartDTO cart = cartService.removeFromCart(userId, cartId, productId);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<Void> clearCart(
            @PathVariable UUID cartId,
            @AuthenticationPrincipal UserDetails userDetails) {
        
        cartService.clearCart(cartId);
        return ResponseEntity.ok().build();
    }
}
