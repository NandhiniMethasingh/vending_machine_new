package com.vending.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vending.dto.ApiResponse;
import com.vending.dto.CartCreateRequest;
import com.vending.dto.CartDeleteRequest;
import com.vending.dto.CartResponseDto;
import com.vending.dto.CartStatusUpdateRequest;
import com.vending.dto.CartUpdateRequest;
import com.vending.dto.CheckoutRequest;
import com.vending.entity.Cart;
import com.vending.entity.CartItem;
import com.vending.repository.CartItemRepository;
import com.vending.repository.CartRepository;
import com.vending.repository.RateCardRepository;
import com.vending.utils.Constants;

@Service
@Transactional
public class CartWriteService {
    
    private static final Logger logger = LoggerFactory.getLogger(CartWriteService.class);

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private RateCardRepository rateCardRepo;

    /**
     * Generate a unique session ID with timestamp and UUID
     */
    private String generateUniqueSessionId() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        return "SESSION_" + timestamp + "_" + uuid;
    }

    /**
     * Check if session has expired (2 minutes from creation)
     */
    private boolean isSessionExpired(LocalDateTime createdAt) {
        return createdAt != null && createdAt.plusMinutes(2).isBefore(LocalDateTime.now());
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
            
            logger.info("🛒 CART CREATED - Sending sessionId to client: {}", sessionId);
            logger.info("🛒 CART CREATED - Updated cart table with cartId: {}, sessionId: {}", cart.getCartId(), sessionId);
            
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
        logger.info("Updating cart items for session ID: {},{}", request.getSessionId());
        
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
        logger.info("💳 CHECKOUT - Received sessionId from client: {}", request.getSessionId());
        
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

        if (quantity <= 0) {
            cartItemRepository.deleteByCartIdAndItemId(cartId, itemId);
            return;
        }
        
        

        BigDecimal unitPrice = getMachineItemPrice(itemId);
        if (unitPrice == null) {
            throw new RuntimeException("Item not available in this machine");
        }

        Optional<CartItem> existingItem =
                cartItemRepository.findByCartIdAndItemIdAndStatus(cartId, itemId, 1);

        if (existingItem.isPresent()) {
            CartItem cartItem = existingItem.get();

            //  ADDITIVE LOGIC
            int newQty = cartItem.getQuantity() + quantity;

            cartItem.setQuantity(newQty);
            cartItem.setUnitPrice(unitPrice);
            cartItem.setTotalAmount(
                    unitPrice.multiply(BigDecimal.valueOf(newQty))
            );

            cartItemRepository.save(cartItem);

        } else {
            CartItem cartItem = new CartItem();
            cartItem.setCartId(cartId);
            cartItem.setItemId(itemId);
            cartItem.setQuantity(quantity);
            cartItem.setUnitPrice(unitPrice);
            cartItem.setTotalAmount(
                    unitPrice.multiply(BigDecimal.valueOf(quantity))
            );
            cartItem.setStatus(1);

            cartItemRepository.save(cartItem);
        }
    }


    private BigDecimal getMachineItemPrice(Integer itemId) {

        logger.debug("Fetching price for item {} on machine {}", itemId);

        BigDecimal price =
        		rateCardRepo.findActivePriceByItemId(itemId).get(0);

        if (price == null) {
            throw new RuntimeException(
                "Price not configured for item " + itemId 
               
            );
        }

        return price;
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
    
    @Transactional
    public boolean updateCartStatus(CartStatusUpdateRequest request) {

        List<Cart> carts =
            cartRepository.findBySessionId(request.getSessionId());

        for (Cart cart : carts) {

            logger.info(
                "Checking cart: cartId={}, status={}, machineId={}",
                cart.getCartId(),
                cart.getStatus(),
                cart.getVmMchId()
            );

            //  Allow closing ACTIVE or CHECKED_OUT carts
            if (
                (cart.getStatus() == Constants.CART_STATUS_ACTIVE ||
                 cart.getStatus() == Constants.CART_STATUS_CHECKED_OUT)
                &&
                cart.getVmMchId().equals(request.getMachineId())
            ) {

                if (request.getCartId() != null &&
                    !cart.getCartId().equals(request.getCartId())) {
                    continue;
                }

                cart.setStatus(request.getStatus());
                cart.setUpdatedOn(LocalDateTime.now());
                cartRepository.save(cart);

                logger.info(
                    "Cart {} status updated to {}",
                    cart.getCartId(),
                    request.getStatus()
                );

                return true;
            }
        }

        return false;
    }


}
