package com.vending.service;

import com.vending.dto.CartResponseDto;
import com.vending.repository.CartReadRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional(readOnly = true)
public class CartReadService {
    
    private static final Logger logger = LoggerFactory.getLogger(CartReadService.class);
    
    private final CartReadRepository cartReadRepository;
    
    @Autowired
    public CartReadService(CartReadRepository cartReadRepository) {
        this.cartReadRepository = cartReadRepository;
    }
    
    /**
     * Check if session has expired (24 hours from creation)
     */
    private boolean isSessionExpired(LocalDateTime createdAt) {
        return createdAt != null && createdAt.plusMinutes(2).isBefore(LocalDateTime.now());
    }
    
    public CartResponseDto getCartBySession(String sessionId) {
        logger.info("Fetching cart for session ID: {}", sessionId);
        
        try {
            if (sessionId == null || sessionId.trim().isEmpty()) {
                logger.warn("Session ID is null or empty");
                return createEmptyCartResponse(sessionId, null, "Session ID is required");
            }
            
            CartResponseDto cart = cartReadRepository.findCartBySession(sessionId);
            
            if (cart == null) {
                logger.info("No active cart found for session ID: {}", sessionId);
                return createEmptyCartResponse(sessionId, null, "Cart not found");
            }
            
            // Check if session has expired
            if (cart.getCreatedAt() != null && isSessionExpired(cart.getCreatedAt())) {
                logger.warn("Session expired for session ID: {} (created: {})", sessionId, cart.getCreatedAt());
                return createEmptyCartResponse(sessionId, null, "Session expired - please create a new cart");
            }
            
            cart.setMessage("Cart retrieved successfully");
            logger.info("Successfully retrieved cart {} for session ID: {}", cart.getCartId(), sessionId);
            return cart;
            
        } catch (Exception e) {
            logger.error("Error fetching cart for session ID: {}", sessionId, e);
            return createEmptyCartResponse(sessionId, null, "Failed to retrieve cart");
        }
    }
    
    public CartResponseDto getCartBySessionAndMachine(String sessionId, Integer vmMchId) {
        logger.info("Fetching cart for session ID: {} and machine ID: {}", sessionId, vmMchId);
        
        try {
            if (sessionId == null || sessionId.trim().isEmpty()) {
                logger.warn("Session ID is null or empty");
                return createEmptyCartResponse(sessionId, vmMchId, "Session ID is required");
            }
            
            if (vmMchId == null || vmMchId <= 0) {
                logger.warn("Invalid machine ID: {}", vmMchId);
                return createEmptyCartResponse(sessionId, vmMchId, "Valid machine ID is required");
            }
            
            CartResponseDto cart = cartReadRepository.findCartBySessionAndMachine(sessionId, vmMchId);
            
            if (cart == null) {
                logger.info("No active cart found for session ID: {} and machine ID: {}", sessionId, vmMchId);
                return createEmptyCartResponse(sessionId, vmMchId, "Cart not found");
            }
            
            // Check if session has expired
            if (cart.getCreatedAt() != null && isSessionExpired(cart.getCreatedAt())) {
                logger.warn("Session expired for session ID: {} (created: {})", sessionId, cart.getCreatedAt());
                return createEmptyCartResponse(sessionId, vmMchId, "Session expired - please create a new cart");
            }
            
            cart.setMessage("Cart retrieved successfully");
            logger.info("Successfully retrieved cart {} for session ID: {} and machine ID: {}", 
                       cart.getCartId(), sessionId, vmMchId);
            return cart;
            
        } catch (Exception e) {
            logger.error("Error fetching cart for session ID: {} and machine ID: {}", sessionId, vmMchId, e);
            return createEmptyCartResponse(sessionId, vmMchId, "Failed to retrieve cart");
        }
    }
    
    public boolean existsActiveCart(String sessionId, Integer vmMchId) {
        logger.debug("Checking if active cart exists for session ID: {} and machine ID: {}", sessionId, vmMchId);
        
        try {
            if (sessionId == null || sessionId.trim().isEmpty() || vmMchId == null || vmMchId <= 0) {
                return false;
            }
            
            return cartReadRepository.existsActiveCart(sessionId, vmMchId);
            
        } catch (Exception e) {
            logger.error("Error checking cart existence for session ID: {} and machine ID: {}", sessionId, vmMchId, e);
            return false;
        }
    }
    
    private CartResponseDto createEmptyCartResponse(String sessionId, Integer vmMchId, String message) {
        CartResponseDto response = new CartResponseDto();
        response.setSessionId(sessionId);
        response.setVmMchId(vmMchId);
        response.setTotalPieces(0);
        response.setTotalAmount(java.math.BigDecimal.ZERO);
        response.setStatus(0);
        response.setMessage(message);
        return response;
    }
}
