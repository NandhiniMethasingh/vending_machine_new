package com.vending.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vending.dto.CartStatusUpdateRequest;
import com.vending.dto.OrderCreateRequest;
import com.vending.dto.OrderResponseDto;
import com.vending.dto.PaymentCreateRequest;
import com.vending.dto.PaymentResponseDto;
import com.vending.entity.Cart;
import com.vending.entity.Order;
import com.vending.entity.OrderItem;
import com.vending.entity.RateCard;
import com.vending.entity.VmRowItem;
import com.vending.entity.VmRowStock;
import com.vending.repository.CartRepository;
import com.vending.repository.OrderItemWriteRepository;
import com.vending.repository.OrderWriteRepository;
import com.vending.repository.RateCardRepository;
import com.vending.repository.VmRowItemRepository;
import com.vending.repository.VmRowStockRepository;
import com.vending.service.PaymentWriteService;
import com.vending.utils.Constants;

@Service
@Transactional
public class OrderWriteService {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderWriteService.class);
    
    private final OrderWriteRepository orderWriteRepository;
    private final OrderItemWriteRepository orderItemWriteRepository;
    private final CartWriteService cartWriteService;
    private final OrderCheckoutService orderCheckoutService;
    private final CartRepository cartRepository;
    private final VmRowItemRepository vmRowItemRepository;
    private final VmRowStockRepository vmRowStockRepository;
    private final RateCardRepository rateCardRepository;
    private final PaymentWriteService paymentWriteService;
    
    @Autowired
    public OrderWriteService(OrderWriteRepository orderWriteRepository, 
                           OrderItemWriteRepository orderItemWriteRepository,
                           CartWriteService cartWriteService, 
                           OrderCheckoutService orderCheckoutService,
                           CartRepository cartRepository,
                           VmRowItemRepository vmRowItemRepository,
                           VmRowStockRepository vmRowStockRepository,
                           RateCardRepository rateCardRepository,
                           PaymentWriteService paymentWriteService) {
        this.orderWriteRepository = orderWriteRepository;
        this.orderItemWriteRepository = orderItemWriteRepository;
        this.cartWriteService=cartWriteService;
		this.orderCheckoutService = orderCheckoutService;
        this.cartRepository = cartRepository;
        this.vmRowItemRepository = vmRowItemRepository;
        this.vmRowStockRepository = vmRowStockRepository;
        this.rateCardRepository = rateCardRepository;
        this.paymentWriteService = paymentWriteService;
    }
    
    public OrderResponseDto createOrder(OrderCreateRequest request) {
        logger.info("Creating order for session ID: {} and machine ID: {}", 
                   request.getSessionId(), request.getVmMchId());
        logger.info("💳 ORDER CREATE - Received sessionId from client: {}", request.getSessionId());
        
        try {
            // 1. Validate sessionId exists in tb_cart (foreign key constraint)
            if (!isSessionValid(request.getSessionId())) {
                return createErrorResponse("Invalid session ID - session not found");
            }
            
            // 2. Validate session and cart (optional validation)
            Cart cart = validateSessionAndCart(request.getSessionId(), request.getCartId(), request.getVmMchId());
            
            // 3. Validate item availability in machine
            validateItemAvailability(request.getVmMchId(), request.getItems());
            
            // 4. Create order with REQUEST sessionId (directly from payload)
            Order order = new Order();
            order.setSessionId(request.getSessionId()); // FROM REQUEST PAYLOAD
            order.setVmMchId(request.getVmMchId());
            order.setCartId(request.getCartId());
            order.setUserId(cart != null ? cart.getUserId() : null);
            order.setPaidStatus(request.getPaidStatus() != null ? request.getPaidStatus() : Constants.PAYMENT_STATUS_INITIATED);
            order.setTotalQuantity(request.getTotalQuantity());
            order.setTotalAmount(request.getTotalAmount());
            order.setStatus(request.getStatus());
            order.setPaymentReference(request.getPaymentReference());
            
            order = orderWriteRepository.save(order);
            
            // 5. Create order items with machine-specific pricing
            List<OrderItem> orderItems = createOrderItems(order.getOrderId(), request.getVmMchId(), request.getItems());
            orderItemWriteRepository.saveAll(orderItems);
            
            logger.info("Successfully created order {} with {} items", order.getOrderId(), orderItems.size());
            
            // 6. Update cart status to CHECKED_OUT if cart exists
            if (cart != null) {
                CartStatusUpdateRequest cartStatusRequest = new CartStatusUpdateRequest();
                cartStatusRequest.setSessionId(request.getSessionId());
                cartStatusRequest.setMachineId(request.getVmMchId());
                cartStatusRequest.setCartId(request.getCartId());
                cartStatusRequest.setStatus(Constants.CART_STATUS_CHECKED_OUT);
                
                boolean cartStatusUpdated = cartWriteService.updateCartStatus(cartStatusRequest);
                logger.info("Cart status updated to CHECKED_OUT: {}", cartStatusUpdated);
            }
            
            // 7. Initiate payment integration
            PaymentResponseDto paymentResponse = initiatePaymentIntegration(order, request);
            
            return buildOrderResponse(order, orderItems, paymentResponse);
            
        } catch (Exception e) {
            logger.error("Error creating order", e);
            return createErrorResponse("Order creation failed: " + e.getMessage());
        }
    }
    
    private boolean isSessionValid(String sessionId) {
        // Check if sessionId exists in tb_cart (for foreign key constraint)
        return cartRepository.existsBySessionId(sessionId);
    }
    
    private Cart validateSessionAndCart(String sessionId, Integer cartId, Integer vmMchId) {
        if (cartId != null) {
            Cart cart = cartRepository.findById(cartId).orElse(null);
            if (cart == null || !sessionId.equals(cart.getSessionId()) || !vmMchId.equals(cart.getVmMchId())) {
                throw new IllegalArgumentException("Invalid cart reference for session and machine");
            }
            return cart;
        }
        return null;
    }
    
    private void validateItemAvailability(Integer vmMchId, List<OrderCreateRequest.OrderItemRequest> items) {
        for (OrderCreateRequest.OrderItemRequest item : items) {
            //// Check if item exists in machine
            VmRowItem vmItem = vmRowItemRepository.findByVmiVmMchIdAndVmiRowId(vmMchId, item.getItemId())
                .orElseThrow(() -> new IllegalArgumentException("Item " + item.getItemId() + " not available in machine"));
            
            // Check stock availability
            VmRowStock stock = vmRowStockRepository.findByVmsVmiId(vmItem.getVmiId())
                .orElseThrow(() -> new IllegalArgumentException("No stock information for item " + item.getItemId()));
            
            if (stock.getVmsQuantity() < item.getTotalQuantity()) {
                throw new IllegalArgumentException("Insufficient stock for item " + item.getItemId() + 
                    ". Available: " + stock.getVmsQuantity() + ", Requested: " + item.getTotalQuantity());
            }
        }
    }
    
    private List<OrderItem> createOrderItems(Integer orderId, Integer vmMchId, List<OrderCreateRequest.OrderItemRequest> items) {
        List<OrderItem> orderItems = new ArrayList<>();
        
        for (OrderCreateRequest.OrderItemRequest itemRequest : items) {
            // Get machine-specific price from rate card (using default location for now)
            RateCard rateCard = rateCardRepository.findByRcmVmLocationIdAndRcmItemIdAndRcmStatus(1, itemRequest.getItemId(), 1)
                .orElseThrow(() -> new IllegalArgumentException("No pricing found for item " + itemRequest.getItemId()));
            
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(orderId);
            orderItem.setItemId(itemRequest.getItemId());
            orderItem.setItemStatus(itemRequest.getItemStatus() != null ? itemRequest.getItemStatus() : 1);
            orderItem.setUnitPrice(rateCard.getRcmItemPrice()); // Use machine-specific price
            orderItem.setTotalQuantity(itemRequest.getTotalQuantity());
            orderItem.setTotalAmount(rateCard.getRcmItemPrice().multiply(new java.math.BigDecimal(itemRequest.getTotalQuantity())));
            
            orderItems.add(orderItem);
        }
        
        return orderItems;
    }
    
    private PaymentResponseDto initiatePaymentIntegration(Order order, OrderCreateRequest request) {
        try {
            logger.info("Initiating payment integration for order: {}", order.getOrderId());
            
            // Create payment request
            PaymentCreateRequest paymentRequest = new PaymentCreateRequest();
            paymentRequest.setSessionId(request.getSessionId());
            paymentRequest.setVmMchId(request.getVmMchId());
            paymentRequest.setOrderId(order.getOrderId());
            paymentRequest.setTotalAmount(order.getTotalAmount());
            paymentRequest.setStatus(Constants.PAYMENT_STATUS_INITIATED); // 2 = INITIATED
            paymentRequest.setPaymentMode(1); // Default to CARD
            paymentRequest.setTransactionReference("ORD-" + order.getOrderId());
            paymentRequest.setAttemptKey(null); // Will be generated
            paymentRequest.setGatewayPaymentId(null);
            paymentRequest.setGatewayResponse(null);
            paymentRequest.setFailureReason(null);
            paymentRequest.setRefundAmount(null);
            paymentRequest.setRefundReference(null);
            
            // Call payment service
            return paymentWriteService.createPayment(paymentRequest);
            
        } catch (Exception e) {
            logger.error("Payment integration failed for order {}: {}", order.getOrderId(), e.getMessage());
            // Return payment response with error
            PaymentResponseDto errorResponse = new PaymentResponseDto();
            errorResponse.setMessage("Payment integration failed: " + e.getMessage());
            return errorResponse;
        }
    }
    
    private OrderResponseDto buildOrderResponse(Order order, List<OrderItem> orderItems, PaymentResponseDto paymentResponse) {
        OrderResponseDto response = new OrderResponseDto();
        response.setOrderId(order.getOrderId());
        response.setSessionId(order.getSessionId());
        response.setVmMchId(order.getVmMchId());
        response.setCartId(order.getCartId());
        response.setUserId(order.getUserId());
        response.setPaidStatus(order.getPaidStatus());
        response.setTotalQuantity(order.getTotalQuantity());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus());
        response.setPaymentReference(order.getPaymentReference());
        response.setCreatedAt(order.getCreatedAt());
        response.setUpdatedOn(order.getUpdatedOn());
        
        // Include payment information if available
        if (paymentResponse != null) {
            response.setMessage("Order created with payment: " + paymentResponse.getMessage());
        } else {
            response.setMessage("Order created successfully");
        }
        
        return response;
    }
    
    private OrderResponseDto createErrorResponse(String message) {
        OrderResponseDto response = new OrderResponseDto();
        response.setMessage(message);
        return response;
    }
    
    public OrderResponseDto updateOrderStatus(Integer orderId, Integer status) {
        logger.info("Updating order status for order ID: {} to status: {}", orderId, status);
        
        try {
            Order order = orderWriteRepository.findById(orderId).orElse(null);
            if (order == null) {
                return createErrorResponse("Order not found");
            }
            
            order.setStatus(status);
            order = orderWriteRepository.save(order);
            logger.info("Successfully updated order status for order ID: {}", orderId);
            
            return buildOrderResponse(order, null, null);
            
        } catch (Exception e) {
            logger.error("Failed to update order status for order ID: {}", orderId, e);
            return createErrorResponse("Failed to update order status: " + e.getMessage());
        }
    }
    
    public OrderResponseDto updatePaidStatus(Integer orderId, Integer paidStatus, String paymentReference) {
        logger.info("Updating paid status for order ID: {} to status: {}", orderId, paidStatus);
        
        try {
            Order order = orderWriteRepository.findById(orderId).orElse(null);
            if (order == null) {
                return createErrorResponse("Order not found");
            }
            
            order.setPaidStatus(paidStatus);
            if (paymentReference != null) {
                order.setPaymentReference(paymentReference);
            }
            order = orderWriteRepository.save(order);
            logger.info("Successfully updated paid status for order ID: {}", orderId);
            
            return buildOrderResponse(order, null, null);
            
        } catch (Exception e) {
            logger.error("Failed to update paid status for order ID: {}", orderId, e);
            return createErrorResponse("Failed to update paid status: " + e.getMessage());
        }
    }
    
    public boolean deleteOrder(Integer orderId) {
        logger.info("Deleting order with ID: {}", orderId);
        
        try {
            Order order = orderWriteRepository.findById(orderId).orElse(null);
            if (order == null) {
                return false;
            }
            
            orderWriteRepository.delete(order);
            logger.info("Successfully deleted order with ID: {}", orderId);
            return true;
            
        } catch (Exception e) {
            logger.error("Failed to delete order with ID: {}", orderId, e);
            return false;
        }
    }
}
