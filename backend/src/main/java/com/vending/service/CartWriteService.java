package com.vending.service;

import com.vending.dto.*;
import com.vending.entity.Cart;
import com.vending.entity.CartItem;
import com.vending.repository.CartItemRepository;
import com.vending.repository.CartRepository;
import com.vending.repository.VmRowItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class CartWriteService {
    
    private static final Logger logger = LoggerFactory.getLogger(CartWriteService.class);

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private VmRowItemRepository vmRowItemRepository;

    /**
     * Generate a unique session ID with timestamp and UUID
     */
    private String generateUniqueSessionId() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        return "SESSION_" + timestamp + "_" + uuid;
    }

    /**
     * Check if session has expired (24 hours from creation)
     */
    private boolean isSessionExpired(LocalDateTime createdAt) {
        return createdAt != null && createdAt.plusHours(24).isBefore(LocalDateTime.now());
    }

    public CartResponseDto createCart(CartCreateRequest request) {
        logger.info("Creating cart for machine ID: {}", request.getMachineId());
        
        try {
            // Generate unique session ID if not provided
            String sessionId = request.getSessionId();
            if (sessionId == null || sessionId.trim().isEmpty()) {
                sessionId = generateUniqueSessionId();
                logger.info("Generated new session ID: {}", sessionId);
            }
            
            // Create new cart
            Cart cart = new Cart();
            cart.setSessionId(sessionId);
            cart.setVmMchId(request.getMachineId());
            cart.setStatus(1); // Active
            cart.setCreatedAt(LocalDateTime.now());
            cart.setUpdatedOn(LocalDateTime.now());
            cart = cartRepository.save(cart);

            logger.info("Successfully created cart {} for session ID: {} and machine ID: {}", 
                       cart.getCartId(), sessionId, request.getMachineId());
            
            CartResponseDto response = new CartResponseDto();
            response.setCartId(cart.getCartId());
            response.setSessionId(cart.getSessionId());
            response.setVmMchId(cart.getVmMchId());
            response.setStatus(cart.getStatus());
            response.setCreatedAt(cart.getCreatedAt());
            response.setUpdatedOn(cart.getUpdatedOn());
            response.setItems(new ArrayList<>());
            response.setTotalPieces(0);
            response.setTotalAmount(BigDecimal.ZERO);
            response.setMessage("Cart created successfully with session ID: " + sessionId);
            return response;
        } catch (Exception e) {
            logger.error("Failed to create cart for machine ID: {}", request.getMachineId(), e);
            CartResponseDto response = new CartResponseDto();
            response.setSessionId(request.getSessionId());
            response.setVmMchId(request.getMachineId());
            response.setTotalPieces(0);
            response.setTotalAmount(BigDecimal.ZERO);
            response.setMessage("Failed to create cart");
            return response;
        }
    }

    // Read operations removed - use CartReadService instead

    public CartResponseDto updateCartItems(CartUpdateRequest request) {
        logger.info("Updating cart items for session ID: {}", request.getSessionId());
        
        try {
            // Find cart by session ID only
            List<Cart> carts = cartRepository.findBySessionId(request.getSessionId());
            Optional<Cart> cartOpt = carts.stream()
                .filter(c -> c.getStatus() == 1)
                .findFirst();
            
            if (!cartOpt.isPresent()) {
                logger.warn("No active cart found for session ID: {}", request.getSessionId());
                CartResponseDto response = new CartResponseDto();
                response.setSessionId(request.getSessionId());
                response.setTotalPieces(0);
                response.setTotalAmount(BigDecimal.ZERO);
                response.setMessage("Cart not found");
                return response;
            }

            Cart cart = cartOpt.get();

            // Process each item
            for (CartUpdateRequest.ItemQuantityRequest itemRequest : request.getItems()) {
                updateSingleCartItem(cart.getCartId(), itemRequest.getItemId(), itemRequest.getQuantity());
            }

            // Update cart totals
            updateCartTotals(cart.getCartId());

            logger.info("Successfully updated cart {} for session ID: {}", cart.getCartId(), request.getSessionId());
            CartResponseDto response = new CartResponseDto();
            response.setCartId(cart.getCartId());
            response.setSessionId(cart.getSessionId());
            response.setVmMchId(cart.getVmMchId());
            response.setTotalPieces(0);
            response.setTotalAmount(BigDecimal.ZERO);
            response.setMessage("Cart updated successfully");
            return response;
        } catch (Exception e) {
            logger.error("Failed to update cart items for session ID: {}", request.getSessionId(), e);
            CartResponseDto response = new CartResponseDto();
            response.setSessionId(request.getSessionId());
            response.setTotalPieces(0);
            response.setTotalAmount(BigDecimal.ZERO);
            response.setMessage("Failed to update cart");
            return response;
        }
    }

    public CartResponseDto deleteCartItems(CartDeleteRequest request) {
        logger.info("Deleting cart items for session ID: {}", request.getSessionId());
        
        try {
            // Find cart by session ID only
            List<Cart> carts = cartRepository.findBySessionId(request.getSessionId());
            Optional<Cart> cartOpt = carts.stream()
                .filter(c -> c.getStatus() == 1)
                .findFirst();
            
            if (!cartOpt.isPresent()) {
                logger.warn("No active cart found for session ID: {}", request.getSessionId());
                CartResponseDto response = new CartResponseDto();
                response.setSessionId(request.getSessionId());
                response.setTotalPieces(0);
                response.setTotalAmount(BigDecimal.ZERO);
                response.setMessage("Cart not found");
                return response;
            }

            Cart cart = cartOpt.get();

            // Delete items
            if (request.getItemIds() != null && !request.getItemIds().isEmpty()) {
                cartItemRepository.deleteByCartIdAndItemIds(cart.getCartId(), request.getItemIds());
            }

            // Update cart totals
            updateCartTotals(cart.getCartId());

            logger.info("Successfully deleted items from cart {} for session ID: {}", cart.getCartId(), request.getSessionId());
            CartResponseDto response = new CartResponseDto();
            response.setCartId(cart.getCartId());
            response.setSessionId(cart.getSessionId());
            response.setVmMchId(cart.getVmMchId());
            response.setTotalPieces(0);
            response.setTotalAmount(BigDecimal.ZERO);
            response.setMessage("Items removed from cart");
            return response;
        } catch (Exception e) {
            logger.error("Failed to delete cart items for session ID: {}", request.getSessionId(), e);
            CartResponseDto response = new CartResponseDto();
            response.setTotalPieces(0);
            response.setTotalAmount(BigDecimal.ZERO);
            response.setMessage("Failed to remove items");
            return response;
        }
    }

    public ApiResponse<String> checkout(CheckoutRequest request) {
        logger.info("Processing checkout for session ID: {}", request.getSessionId());
        
        try {
            // Find cart by session ID only
            List<Cart> carts = cartRepository.findBySessionId(request.getSessionId());
            Optional<Cart> cartOpt = carts.stream()
                .filter(c -> c.getStatus() == 1)
                .findFirst();
            
            if (!cartOpt.isPresent()) {
                logger.warn("No active cart found for session ID: {}", request.getSessionId());
                return ApiResponse.error("Cart not found", "CART_NOT_FOUND");
            }

            Cart cart = cartOpt.get();
            
            // Check if cart has items
            List<CartItem> items = cartItemRepository.findByCartIdAndStatus(cart.getCartId(), 1);
            if (items.isEmpty()) {
                logger.warn("Cart {} is empty for session ID: {}", cart.getCartId(), request.getSessionId());
                return ApiResponse.error("Cart is empty", "EMPTY_CART");
            }

            // Here you would create order and initiate payment
            // For now, return success with mock payment URL
            String orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            String paymentUrl = "https://payment.gateway/pay/" + orderId;

            logger.info("Checkout initiated for cart {} with order ID: {}", cart.getCartId(), orderId);
            return ApiResponse.success(paymentUrl, "Checkout initiated successfully");
        } catch (Exception e) {
            logger.error("Checkout failed for session ID: {}", request.getSessionId(), e);
            return ApiResponse.error("Checkout failed", "CHECKOUT_ERROR");
        }
    }

    private void updateSingleCartItem(Integer cartId, Integer itemId, Integer quantity) {
        logger.debug("Updating cart item: cartId={}, itemId={}, quantity={}", cartId, itemId, quantity);
        
        if (quantity <= 0) {
            // Remove item if quantity is 0 or negative
            cartItemRepository.deleteByCartIdAndItemId(cartId, itemId);
            logger.debug("Removed item {} from cart {}", itemId, cartId);
            return;
        }

        // Get item price from vm_row_item (machine-specific pricing)
        BigDecimal unitPrice = getMachineItemPrice(itemId);
        if (unitPrice == null) {
            logger.error("Item {} not available in any machine", itemId);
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
            logger.debug("Updated existing item {} in cart {} with quantity {}", itemId, cartId, quantity);
        } else {
            // Add new item
            CartItem cartItem = new CartItem();
            cartItem.setCartId(cartId);
            cartItem.setItemId(itemId);
            cartItem.setQuantity(quantity);
            cartItem.setUnitPrice(unitPrice);
            cartItem.setStatus(1);
            cartItemRepository.save(cartItem);
            logger.debug("Added new item {} to cart {} with quantity {}", itemId, cartId, quantity);
        }
    }

    private BigDecimal getMachineItemPrice(Integer itemId) {
        // This would typically query rate card based on machine location
        // For now, return a mock price
        logger.debug("Getting price for item {}", itemId);
        return BigDecimal.valueOf(35.00); // Default price
    }

    private void updateCartTotals(Integer cartId) {
        logger.debug("Updating totals for cart {}", cartId);
        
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
            logger.debug("Updated cart {} totals: pieces={}, amount={}", cartId, totalPieces, totalAmount);
        } else {
            logger.error("Cart {} not found when updating totals", cartId);
        }
    }
}
