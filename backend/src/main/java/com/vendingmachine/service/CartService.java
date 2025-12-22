package com.vendingmachine.service;

import com.vendingmachine.entity.Cart;
import com.vendingmachine.entity.CartItem;
import com.vendingmachine.repository.CartRepository;
import com.vendingmachine.repository.CartItemRepository;
import com.vendingmachine.repository.TempUserRepository;
import com.vendingmachine.repository.VendingMachineRepository;
import com.vendingmachine.dto.AddToCartRequest;
import com.vendingmachine.dto.CartResponse;
import com.vendingmachine.dto.CartItemResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CartService {
    
    @Autowired
    private CartRepository cartRepository;
    
    @Autowired
    private CartItemRepository cartItemRepository;
    
    @Autowired
    private TempUserRepository tempUserRepository;
    
    @Autowired
    private VendingMachineRepository vendingMachineRepository;
    
    public CartResponse addToCart(AddToCartRequest request) {
        // Validate temp user session
        if (!tempUserRepository.findBySessionId(request.getSessionId()).isPresent()) {
            throw new RuntimeException("Invalid session");
        }
        
        // Find or create cart for this user and machine
        Cart cart = cartRepository.findActiveCartByUserAndMachine(1, request.getMachineId())
            .orElseGet(() -> {
                Cart newCart = new Cart();
                newCart.setUserId(1); // For temp users, we'll use user ID 1
                newCart.setMachineId(request.getMachineId());
                newCart.setStatus(1); // Active status
                return cartRepository.save(newCart);
            });
        
        // Check if item already exists in cart
        Optional<CartItem> existingItem = cartItemRepository.findByCartIdAndItemId(
            cart.getId(), request.getItemId());
        
        CartItem cartItem;
        if (existingItem.isPresent()) {
            // Update quantity of existing item
            cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
            cartItemRepository.save(cartItem);
        } else {
            // Create new cart item
            cartItem = new CartItem();
            cartItem.setCartId(cart.getId());
            cartItem.setItemId(request.getItemId());
            cartItem.setQuantity(request.getQuantity());
            cartItem.setUnitPrice(request.getUnitPrice());
            cartItem.setTaxRate(request.getTaxRate() != null ? request.getTaxRate() : BigDecimal.ZERO);
            cartItemRepository.save(cartItem);
        }
        
        // Update cart totals
        updateCartTotals(cart);
        
        return getCartResponse(cart.getId());
    }
    
    public CartResponse getCartBySession(String sessionId) {
        // Validate temp user session
        if (!tempUserRepository.findBySessionId(sessionId).isPresent()) {
            throw new RuntimeException("Invalid session");
        }
        
        // Find active cart for this user
        Optional<Cart> cart = cartRepository.findActiveCartByUser(1);
        
        if (cart.isPresent()) {
            return getCartResponse(cart.get().getId());
        } else {
            // Return empty cart response
            CartResponse response = new CartResponse();
            response.setCartId(null);
            response.setTotalPieces(0);
            response.setTotalAmount(BigDecimal.ZERO);
            response.setStatus("EMPTY");
            response.setItems(List.of());
            return response;
        }
    }
    
    public void removeFromCart(Integer cartId, Integer itemId) {
        Optional<CartItem> cartItem = cartItemRepository.findByCartIdAndItemId(cartId, itemId);
        if (cartItem.isPresent()) {
            cartItemRepository.delete(cartItem.get());
            
            // Update cart totals
            Optional<Cart> cart = cartRepository.findById(cartId);
            if (cart.isPresent()) {
                updateCartTotals(cart.get());
            }
        }
    }
    
    public void clearCart(Integer cartId) {
        List<CartItem> items = cartItemRepository.findByCartId(cartId);
        cartItemRepository.deleteAll(items);
        
        // Update cart totals
        Optional<Cart> cart = cartRepository.findById(cartId);
        if (cart.isPresent()) {
            cart.get().setTotalPieces(0);
            cart.get().setTotalAmount(BigDecimal.ZERO);
            cartRepository.save(cart.get());
        }
    }
    
    private void updateCartTotals(Cart cart) {
        List<CartItem> items = cartItemRepository.findByCartId(cart.getId());
        
        int totalPieces = items.stream()
            .mapToInt(CartItem::getQuantity)
            .sum();
        
        BigDecimal totalAmount = items.stream()
            .map(CartItem::getTotalAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        cart.setTotalPieces(totalPieces);
        cart.setTotalAmount(totalAmount);
        cartRepository.save(cart);
    }
    
    private CartResponse getCartResponse(Integer cartId) {
        Cart cart = cartRepository.findById(cartId)
            .orElseThrow(() -> new RuntimeException("Cart not found"));
        
        List<CartItem> items = cartItemRepository.findByCartId(cartId);
        
        List<CartItemResponse> itemResponses = items.stream()
            .map(this::mapToCartItemResponse)
            .collect(Collectors.toList());
        
        CartResponse response = new CartResponse();
        response.setCartId(cart.getId());
        response.setTotalPieces(cart.getTotalPieces());
        response.setTotalAmount(cart.getTotalAmount());
        response.setStatus(cart.getStatus() == 1 ? "ACTIVE" : "INACTIVE");
        response.setItems(itemResponses);
        
        return response;
    }
    
    private CartItemResponse mapToCartItemResponse(CartItem item) {
        CartItemResponse response = new CartItemResponse();
        response.setCartItemId(item.getId());
        response.setItemId(item.getItemId());
        response.setQuantity(item.getQuantity());
        response.setUnitPrice(item.getUnitPrice());
        response.setTaxRate(item.getTaxRate());
        response.setTotalAmount(item.getTotalAmount());
        return response;
    }
}
