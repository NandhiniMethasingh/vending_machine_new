package com.vending.service;

import com.vending.dto.*;
import com.vending.entity.Cart;
import com.vending.entity.CartItem;
import com.vending.entity.Item;
import com.vending.repository.CartItemRepository;
import com.vending.repository.CartRepository;
import com.vending.repository.VmRowItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private VmRowItemRepository vmRowItemRepository;

    public CartResponse createCart(CartCreateRequest request) {
        try {
            // Check if cart already exists
            Optional<Cart> existingCart = cartRepository.findActiveCartBySessionAndMachine(
                request.getSessionId(), request.getMachineId());
            
            if (existingCart.isPresent()) {
                return getCartDetails(existingCart.get().getCartId(), "Cart already exists");
            }

            // Create new cart
            Cart cart = new Cart();
            cart.setSessionId(request.getSessionId());
            cart.setVmMchId(request.getMachineId());
            cart.setStatus(1); // Active
            cart = cartRepository.save(cart);

            return new CartResponse(
                cart.getCartId(),
                cart.getSessionId(),
                cart.getVmMchId(),
                new ArrayList<>(),
                0,
                BigDecimal.ZERO,
                "Cart created successfully"
            );
        } catch (Exception e) {
            return new CartResponse(null, null, null, null, 0, BigDecimal.ZERO, "Failed to create cart");
        }
    }

    public CartResponse getCart(String sessionId, Integer userId) {
        try {
            if (sessionId != null && !sessionId.isEmpty()) {
                // Find cart by session ID - need to get all carts for this session
                List<Cart> carts = cartRepository.findBySessionId(sessionId);
                Optional<Cart> activeCart = carts.stream()
                    .filter(c -> c.getStatus() == 1)
                    .findFirst();
                
                if (activeCart.isPresent()) {
                    return getCartDetails(activeCart.get().getCartId(), "Cart retrieved successfully");
                }
            }
            return new CartResponse(null, sessionId, null, null, 0, BigDecimal.ZERO, "Cart not found");
        } catch (Exception e) {
            return new CartResponse(null, sessionId, null, null, 0, BigDecimal.ZERO, "Failed to retrieve cart");
        }
    }

    public CartResponse updateCartItems(CartUpdateRequest request) {
        try {
            // Find cart by session ID only
            List<Cart> carts = cartRepository.findBySessionId(request.getSessionId());
            Optional<Cart> cartOpt = carts.stream()
                .filter(c -> c.getStatus() == 1)
                .findFirst();
            
            if (!cartOpt.isPresent()) {
                return new CartResponse(null, request.getSessionId(), null, null, 0, BigDecimal.ZERO, "Cart not found");
            }

            Cart cart = cartOpt.get();

            // Process each item
            for (CartUpdateRequest.ItemQuantityRequest itemRequest : request.getItems()) {
                updateSingleCartItem(cart.getCartId(), itemRequest.getItemId(), itemRequest.getQuantity());
            }

            // Update cart totals
            updateCartTotals(cart.getCartId());

            return getCartDetails(cart.getCartId(), "Cart updated successfully");
        } catch (Exception e) {
            return new CartResponse(null, request.getSessionId(), null, null, 0, BigDecimal.ZERO, "Failed to update cart");
        }
    }

    public CartResponse deleteCartItems(CartDeleteRequest request) {
        try {
            // Find cart by session ID only
            List<Cart> carts = cartRepository.findBySessionId(request.getSessionId());
            Optional<Cart> cartOpt = carts.stream()
                .filter(c -> c.getStatus() == 1)
                .findFirst();
            
            if (!cartOpt.isPresent()) {
                return new CartResponse(null, request.getSessionId(), null, null, 0, BigDecimal.ZERO, "Cart not found");
            }

            Cart cart = cartOpt.get();

            // Delete items
            if (request.getItemIds() != null && !request.getItemIds().isEmpty()) {
                cartItemRepository.deleteByCartIdAndItemIds(cart.getCartId(), request.getItemIds());
            }

            // Update cart totals
            updateCartTotals(cart.getCartId());

            return getCartDetails(cart.getCartId(), "Items removed from cart");
        } catch (Exception e) {
            return new CartResponse(null, request.getSessionId(), null, null, 0, BigDecimal.ZERO, "Failed to remove items");
        }
    }

    public ApiResponse<String> checkout(CheckoutRequest request) {
        try {
            // Find cart by session ID only
            List<Cart> carts = cartRepository.findBySessionId(request.getSessionId());
            Optional<Cart> cartOpt = carts.stream()
                .filter(c -> c.getStatus() == 1)
                .findFirst();
            
            if (!cartOpt.isPresent()) {
                return ApiResponse.error("Cart not found", "CART_NOT_FOUND");
            }

            Cart cart = cartOpt.get();
            
            // Check if cart has items
            List<CartItem> items = cartItemRepository.findByCartIdAndStatus(cart.getCartId(), 1);
            if (items.isEmpty()) {
                return ApiResponse.error("Cart is empty", "EMPTY_CART");
            }

            // Here you would create order and initiate payment
            // For now, return success with mock payment URL
            String orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            String paymentUrl = "https://payment.gateway/pay/" + orderId;

            return ApiResponse.success(paymentUrl, "Checkout initiated successfully");
        } catch (Exception e) {
            return ApiResponse.error("Checkout failed", "CHECKOUT_ERROR");
        }
    }

    private void updateSingleCartItem(Integer cartId, Integer itemId, Integer quantity) {
        if (quantity <= 0) {
            // Remove item if quantity is 0 or negative
            cartItemRepository.deleteByCartIdAndItemId(cartId, itemId);
            return;
        }

        // Get item price from vm_row_item (machine-specific pricing)
        BigDecimal unitPrice = getMachineItemPrice(itemId);
        if (unitPrice == null) {
            throw new RuntimeException("Item not available in this machine");
        }

        // Check if item already exists in cart
        Optional<CartItem> existingItem = cartItemRepository.findByCartIdAndItemIdAndStatus(cartId, itemId, 1);

        if (existingItem.isPresent()) {
            // Update existing item
            CartItem cartItem = existingItem.get();
            cartItem.setQuantity(quantity);
            cartItem.setUnitPrice(unitPrice);
            cartItemRepository.save(cartItem);
        } else {
            // Add new item
            CartItem cartItem = new CartItem();
            cartItem.setCartId(cartId);
            cartItem.setItemId(itemId);
            cartItem.setQuantity(quantity);
            cartItem.setUnitPrice(unitPrice);
            cartItem.setStatus(1);
            cartItemRepository.save(cartItem);
        }
    }

    private BigDecimal getMachineItemPrice(Integer itemId) {
        // This would typically query the rate card based on machine location
        // For now, return a mock price
        return BigDecimal.valueOf(35.00); // Default price
    }

    private void updateCartTotals(Integer cartId) {
        List<CartItem> items = cartItemRepository.findByCartIdAndStatus(cartId, 1);
        
        int totalPieces = items.stream().mapToInt(CartItem::getQuantity).sum();
        BigDecimal totalAmount = items.stream()
            .map(CartItem::getTotalAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        Cart cart = cartRepository.findById(cartId).orElse(null);
        if (cart != null) {
            cart.setTotalPieces(totalPieces);
            cart.setTotalAmount(totalAmount);
            cartRepository.save(cart);
        }
    }

    private CartResponse getCartDetails(Integer cartId, String message) {
        try {
            Cart cart = cartRepository.findById(cartId).orElse(null);
            if (cart == null) {
                return new CartResponse(null, null, null, null, 0, BigDecimal.ZERO, "Cart not found");
            }

            List<CartItem> items = cartItemRepository.findByCartIdAndStatus(cartId, 1);
            List<CartItemDto> itemDtos = items.stream().map(item -> {
                // Get item details (mock for now)
                return new CartItemDto(
                    item.getItemId(),
                    item.getQuantity(),
                    "Item " + item.getItemId(),
                    "Description for item " + item.getItemId(),
                    "https://example.com/images/item" + item.getItemId() + ".jpg",
                    1,
                    item.getUnitPrice(),
                    item.getTotalAmount()
                );
            }).collect(Collectors.toList());

            return new CartResponse(
                cart.getCartId(),
                cart.getSessionId(),
                cart.getVmMchId(),
                itemDtos,
                cart.getTotalPieces(),
                cart.getTotalAmount(),
                message
            );
        } catch (Exception e) {
            return new CartResponse(null, null, null, null, 0, BigDecimal.ZERO, "Failed to get cart details");
        }
    }
}
