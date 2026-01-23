package com.vending.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vending.dto.OrderCheckoutRequest;
import com.vending.dto.OrderCreateRequest;
import com.vending.dto.OrderResponseDto;
import com.vending.dto.PaymentCreateRequest;
import com.vending.dto.PaymentResponseDto;
import com.vending.entity.Cart;
import com.vending.entity.CartItem;
import com.vending.entity.Order;
import com.vending.entity.OrderItem;
import com.vending.repository.CartItemRepository;
import com.vending.repository.CartRepository;
import com.vending.repository.OrderItemWriteRepository;
import com.vending.repository.OrderWriteRepository;
import com.vending.repository.UserRepository;
import com.vending.utils.Constants;

@Service
@Transactional
public class OrderCheckoutService {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderCheckoutService.class);
    
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderWriteRepository orderWriteRepository;
    private final OrderItemWriteRepository orderItemWriteRepository;
    private final UserRepository userRepository;
    private final PaymentWriteService paymentWriteService;
    
    @Autowired
    public OrderCheckoutService(CartRepository cartRepository,
                               CartItemRepository cartItemRepository,
                               OrderWriteRepository orderWriteRepository,
                               OrderItemWriteRepository orderItemWriteRepository,
                               UserRepository userRepository,
                               PaymentWriteService paymentWriteService) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.orderWriteRepository = orderWriteRepository;
        this.orderItemWriteRepository = orderItemWriteRepository;
        this.userRepository = userRepository;
        this.paymentWriteService = paymentWriteService;
    }
    
    public OrderResponseDto createOrderFromCart(OrderCheckoutRequest request) {
        logger.info("Creating order from cart for session ID: {}", request.getSessionId());
        
        try {
            // 1. Find active cart for the session
            List<Cart> carts = cartRepository.findBySessionId(request.getSessionId());
            if (carts.isEmpty()) {
                return createErrorResponse("No active cart found for session: " + request.getSessionId());
            }
            
            Cart cart = carts.get(0);
            
            // 2. Get cart items
            List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getCartId());
            if (cartItems.isEmpty()) {
                return createErrorResponse("Cart is empty");
            }
            
            // 3. Determine user type (guest vs registered)
            Integer userId = determineUserId(request, cart);
            boolean isGuest = (userId == null);
            
            // 4. Create order
            Order order = new Order();
            order.setSessionId(request.getSessionId());
            order.setVmMchId(request.getVmMchId());
            order.setCartId(cart.getCartId());
            order.setUserId(userId); // NULL for guests
            order.setPaidStatus(2); // PENDING
            order.setTotalQuantity(cart.getTotalPieces());
            order.setTotalAmount(cart.getTotalAmount());
            order.setStatus(1); // CREATED
            
            // Generate payment reference
            String paymentReference = generatePaymentReference(isGuest, userId, request.getSessionId());
            order.setPaymentReference(paymentReference);
            
            // Save order
            Order savedOrder = orderWriteRepository.save(order);
            logger.info("Order created with ID: {} for user: {}", savedOrder.getOrderId(), 
                       isGuest ? "GUEST" : "USER-" + userId);
            
            // 5. Create order items from cart items
            List<OrderItem> orderItems = new ArrayList<>();
            for (CartItem cartItem : cartItems) {
                OrderItem orderItem = new OrderItem();
                orderItem.setOrderId(savedOrder.getOrderId());
                orderItem.setItemId(cartItem.getItemId());
                orderItem.setItemStatus(1); // ACTIVE
                orderItem.setUnitPrice(cartItem.getUnitPrice());
                orderItem.setTotalQuantity(cartItem.getQuantity());
                orderItem.setTotalAmount(cartItem.getTotalAmount());
                orderItems.add(orderItem);
            }
            
            // Save order items
            orderItemWriteRepository.saveAll(orderItems);
            
            // 6. Update cart status to CHECKED_OUT
            cart.setStatus(3); // CHECKED_OUT
            cartRepository.save(cart);
            
            // 7. Build response
            OrderResponseDto response = new OrderResponseDto();
            response.setOrderId(savedOrder.getOrderId());
            response.setSessionId(savedOrder.getSessionId());
            response.setVmMchId(savedOrder.getVmMchId());
            response.setCartId(savedOrder.getCartId());
            response.setUserId(savedOrder.getUserId());
            response.setPaidStatus(savedOrder.getPaidStatus());
            response.setTotalQuantity(savedOrder.getTotalQuantity());
            response.setTotalAmount(savedOrder.getTotalAmount());
            response.setStatus(savedOrder.getStatus());
            response.setPaymentReference(savedOrder.getPaymentReference());
            response.setCreatedAt(savedOrder.getCreatedAt());
            response.setIsGuest(isGuest);
            
            return response;
            
        } catch (Exception e) {
            logger.error("Error creating order from cart: {}", e.getMessage(), e);
            return createErrorResponse("Failed to create order: " + e.getMessage());
        }
    }
    
    public PaymentResponseDto initiatePayment(Integer orderId, OrderCheckoutRequest request) {
        logger.info("Initiating payment for order ID: {}", orderId);
        
        try {
            // Create payment request
            PaymentCreateRequest paymentRequest = new PaymentCreateRequest();
            paymentRequest.setSessionId(request.getSessionId());
            paymentRequest.setVmMchId(request.getVmMchId());
            paymentRequest.setOrderId(orderId);
            paymentRequest.setTotalAmount(null); // Will be set from order
            paymentRequest.setPaymentMode(request.getPaymentMode());
            paymentRequest.setAttemptKey(generateAttemptKey());
            
            // Initiate payment
            return paymentWriteService.createPayment(paymentRequest);
            
        } catch (Exception e) {
            logger.error("Error initiating payment: {}", e.getMessage(), e);
            PaymentResponseDto errorResponse = new PaymentResponseDto();
            errorResponse.setMessage("Failed to initiate payment: " + e.getMessage());
            return errorResponse;
        }
    }
    
    public OrderResponseDto getOrderStatus(Integer orderId) {
        try {
            // This would typically use OrderReadService
            // For now, return basic implementation
            OrderResponseDto response = new OrderResponseDto();
            response.setOrderId(orderId);
            response.setMessage("Order status retrieved successfully");
            return response;
            
        } catch (Exception e) {
            logger.error("Error getting order status: {}", e.getMessage(), e);
            return createErrorResponse("Failed to get order status: " + e.getMessage());
        }
    }
    
    private Integer determineUserId(OrderCheckoutRequest request, Cart cart) {
        // Priority 1: Explicit user ID in request (registered user)
        if (request.getUserId() != null) {
            return request.getUserId();
        }
        
        // Priority 2: User ID from cart (guest who registered during session)
        if (cart.getUserId() != null) {
            return cart.getUserId();
        }
        
        // Priority 3: No user ID (guest user)
        return null;
    }
    
    private String generatePaymentReference(boolean isGuest, Integer userId, String sessionId) {
        String prefix = isGuest ? "GUEST" : "USER";
        String suffix = userId != null ? userId.toString() : sessionId;
        return prefix + "-" + suffix + "-" + System.currentTimeMillis();
    }
    
    private String generateAttemptKey() {
        return "ATTEMPT-" + UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
    }
    
    private OrderResponseDto createErrorResponse(String message) {
        OrderResponseDto response = new OrderResponseDto();
        response.setMessage(message);
        return response;
    }
    
   
}

