package com.vending.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.vending.dto.PaymentCreateRequest;
import com.vending.dto.PaymentResponseDto;
import com.vending.entity.Payment;
import com.vending.entity.Order;
import com.vending.entity.Cart;
import com.vending.repository.PaymentWriteRepository;
import com.vending.repository.OrderWriteRepository;
import com.vending.repository.CartRepository;
import com.vending.service.FulfillmentService;
import com.vending.utils.Constants;

@Service
@Transactional
public class PaymentWriteService {
    
    private static final Logger logger = LoggerFactory.getLogger(PaymentWriteService.class);
    
    private final PaymentWriteRepository paymentWriteRepository;
    private final OrderWriteRepository orderWriteRepository;
    private final CartRepository cartRepository;
    private final FulfillmentService fulfillmentService;
    private final RestTemplate restTemplate;
    
    @Value("${payment.gateway.url:http://localhost:8081}")
    private String paymentGatewayUrl;
    
    @Value("${payment.gateway.process-endpoint:/api/v1/payment/process}")
    private String paymentProcessEndpoint;
    
    @Autowired
    public PaymentWriteService(PaymentWriteRepository paymentWriteRepository, OrderWriteRepository orderWriteRepository, CartRepository cartRepository, FulfillmentService fulfillmentService, RestTemplate restTemplate) {
        this.paymentWriteRepository = paymentWriteRepository;
        this.orderWriteRepository = orderWriteRepository;
        this.cartRepository = cartRepository;
        this.fulfillmentService = fulfillmentService;
        this.restTemplate = restTemplate;
    }
    
    public PaymentResponseDto createPayment(PaymentCreateRequest request) {
        logger.info("Creating payment for session ID: {} and order ID: {}", 
                   request.getSessionId(), request.getOrderId());
        
        try {
            // 1. Validate sessionId exists in tb_cart (foreign key constraint)
            logger.info("🔍 PAYMENT VALIDATION - Checking if sessionId exists in tb_cart: {}", request.getSessionId());
            boolean sessionValid = isSessionValid(request.getSessionId());
            logger.info("🔍 PAYMENT VALIDATION - SessionId valid: {}", sessionValid);
            
            if (!sessionValid) {
                logger.error("❌ PAYMENT FAILED - Invalid session ID: {} - session not found in tb_cart", request.getSessionId());
                return createErrorResponse("Invalid session ID - session not found");
            }
            
            // 2. Generate unique attempt key if not provided
            String attemptKey = request.getAttemptKey() != null ? request.getAttemptKey() : generateUniqueAttemptKey();
            
            // 3. Check for duplicate attempt key
            if (paymentWriteRepository.existsByAttemptKey(attemptKey)) {
                return createErrorResponse("Duplicate payment attempt detected");
            }
            
            // 4. Get order total amount from database (override request amount)
            BigDecimal orderTotalAmount = getOrderTotalAmount(request.getOrderId());
            if (orderTotalAmount == null) {
                return createErrorResponse("Order not found");
            }
            
            // 5. Create payment record
            logger.info("💳 PAYMENT CREATION - Creating payment record for sessionId: {}, orderId: {}, amount: {}", 
                       request.getSessionId(), request.getOrderId(), orderTotalAmount);
            
            Payment payment = new Payment();
            payment.setSessionId(request.getSessionId());
            payment.setVmMchId(request.getVmMchId());
            payment.setOrderId(request.getOrderId());
            payment.setTotalAmount(orderTotalAmount); // Override with database amount
            payment.setStatus(request.getStatus() != null ? request.getStatus() : Constants.PAYMENT_STATUS_INITIATED);
            payment.setPaymentMode(request.getPaymentMode());
            payment.setTransactionReference(request.getTransactionReference());
            payment.setAttemptKey(attemptKey);
            payment.setGatewayPaymentId(request.getGatewayPaymentId());
            payment.setGatewayResponse(request.getGatewayResponse());
            payment.setFailureReason(request.getFailureReason());
            payment.setRefundAmount(request.getRefundAmount());
            payment.setRefundReference(request.getRefundReference());
            payment.setRetryCount(0);
            payment.setNextRetryAt(null);
            payment.setInitiatedAt(LocalDateTime.now());
            payment.setCompletedAt(null);
            payment.setLastVerifiedAt(null);
            
            logger.info("💳 PAYMENT CREATION - Saving payment to database...");
            payment = paymentWriteRepository.save(payment);
            logger.info("✅ PAYMENT SAVED - Successfully created payment with ID: {}", payment.getPaymentId());
            logger.info("💳 PAYMENT CREATED - PaymentSessionId updated to DB: {}", payment.getPaymentId());
            logger.info("💳 PAYMENT CREATED - SessionId: {}, OrderId: {}, Amount: {}", 
                       payment.getSessionId(), payment.getOrderId(), payment.getTotalAmount());
            
            // 6. Call payment gateway asynchronously
            callPaymentGatewayAsync(payment.getPaymentId());
            
            return buildPaymentResponse(payment);
            
        } catch (Exception e) {
            logger.error("Failed to create payment for session ID: {} and amount: {}", 
                        request.getSessionId(), request.getTotalAmount(), e);
            return createErrorResponse("Failed to create payment: " + e.getMessage());
        }
    }
    
    private boolean isSessionValid(String sessionId) {
        // Check if sessionId exists in tb_cart (for foreign key constraint)
        return cartRepository.existsBySessionId(sessionId);
    }
    
    private String generateUniqueAttemptKey() {
        return UUID.randomUUID().toString();
    }
    
    private BigDecimal getOrderTotalAmount(Integer orderId) {
        try {
            Order order = orderWriteRepository.findById(orderId).orElse(null);
            if (order != null) {
                return order.getTotalAmount();
            }
            return null;
        } catch (Exception e) {
            logger.error("Failed to get order total amount for order ID: {}", orderId, e);
            return null;
        }
    }
    
    private void callPaymentGatewayAsync(int paymentId) {
        // Asynchronous call to payment gateway
        new Thread(() -> {
            try {
                logger.info("Calling payment gateway for payment ID: {}", paymentId);
                
                // Add small delay to ensure transaction is committed
                Thread.sleep(100);
                
                // Get payment details for amount
                Payment payment = paymentWriteRepository.findById(paymentId).orElse(null);
                if (payment == null) {
                    logger.error("Payment not found for gateway call: {}", paymentId);
                    return;
                }
                
                logger.info("🔗 GATEWAY CALL - Found payment: ID={}, Amount={}, OrderID={}", 
                           paymentId, payment.getTotalAmount(), payment.getOrderId());
                
                // Prepare payment gateway request - ONLY send required fields
                Map<String, Object> gatewayRequest = new HashMap<>();
                gatewayRequest.put("orderId", "ORD-" + payment.getOrderId());
                gatewayRequest.put("amount", payment.getTotalAmount()); // Send as BigDecimal, not String
                
                logger.info("🔗 GATEWAY CALL - Sending request: {}", gatewayRequest);
                
                // Call payment gateway
                String gatewayUrl = paymentGatewayUrl + paymentProcessEndpoint;
                logger.info("🔗 GATEWAY CALL - Calling URL: {}", gatewayUrl);
                
                Map<String, Object> gatewayResponse = restTemplate.postForObject(gatewayUrl, gatewayRequest, Map.class);
                
                logger.info("🔗 GATEWAY RESPONSE - Full Response: {}", gatewayResponse);
                logger.info("🔗 GATEWAY RESPONSE - Response Type: {}", gatewayResponse != null ? gatewayResponse.getClass().getSimpleName() : "null");
                
                if (gatewayResponse != null) {
                    // Log all response fields
                    logger.info("🔗 GATEWAY RESPONSE - All response fields:");
                    gatewayResponse.forEach((key, value) -> {
                        logger.info("   {}: {} ({})", key, value, value != null ? value.getClass().getSimpleName() : "null");
                    });
                    
                    Boolean success = (Boolean) gatewayResponse.get("success");
                    String gatewayPaymentId = (String) gatewayResponse.get("paymentId");
                    String gatewayMessage = (String) gatewayResponse.get("message");
                    String transactionId = (String) gatewayResponse.get("transactionId");
                    String timestamp = (String) gatewayResponse.get("timestamp");
                    String status = (String) gatewayResponse.get("status");
                    
                    logger.info("🔗 GATEWAY RESPONSE - Parsed Details:");
                    logger.info("   ✅ Success: {}", success);
                    logger.info("   💳 PaymentId: {}", gatewayPaymentId);
                    logger.info("   📝 Message: {}", gatewayMessage);
                    logger.info("   🔄 TransactionId: {}", transactionId);
                    logger.info("   ⏰ Timestamp: {}", timestamp);
                    logger.info("   📊 Status: {}", status);
                    logger.info("🔗 GATEWAY RESPONSE - Summary: Payment {} - {}", 
                               success != null && success ? "SUCCESS" : "FAILED", gatewayMessage);
                    
                    // Update payment with gateway response
                    updatePaymentWithGatewayResponse(paymentId, success, gatewayPaymentId, gatewayMessage);
                } else {
                    logger.error("🔗 GATEWAY ERROR - No response received from payment gateway");
                    updatePaymentWithGatewayFailure(paymentId, "No response from payment gateway");
                }
            } catch (Exception gatewayException) {
                logger.error("🔗 GATEWAY ERROR - Payment gateway call failed for payment {}: {}", 
                           paymentId, gatewayException.getMessage(), gatewayException);
                logger.error("🔗 GATEWAY ERROR - Exception Type: {}", gatewayException.getClass().getSimpleName());
                logger.error("🔗 GATEWAY ERROR - Exception Stack Trace:");
                for (StackTraceElement element : gatewayException.getStackTrace()) {
                    logger.error("   at {}", element.toString());
                }
                
                // Update payment with gateway failure
                updatePaymentWithGatewayFailure(paymentId, "Payment gateway unavailable: " + gatewayException.getMessage());
            }
        }).start();
    }
    
    private void updatePaymentWithGatewayResponse(int paymentId, Boolean success, String gatewayPaymentId, String gatewayMessage) {
        try {
            logger.info("🔄 PAYMENT UPDATE - Updating payment {} with gateway response", paymentId);
            logger.info("🔄 PAYMENT UPDATE - Success: {}, GatewayPaymentId: {}, Message: {}", 
                       success, gatewayPaymentId, gatewayMessage);
            
            Payment paymentToUpdate = paymentWriteRepository.findById(paymentId).orElse(null);
            if (paymentToUpdate != null) {
                paymentToUpdate.setGatewayPaymentId(gatewayPaymentId);
                paymentToUpdate.setGatewayResponse(gatewayMessage);
                
                if (success != null && success) {
                    paymentToUpdate.setStatus(Constants.PAYMENT_STATUS_PAID); // PAID status
                    paymentToUpdate.setCompletedAt(LocalDateTime.now());
                    logger.info("✅ PAYMENT SUCCESS - Payment {} marked as PAID", paymentId);
                    
                    // Update order with payment success
                    updateOrderWithPaymentSuccess(paymentToUpdate.getOrderId(), gatewayPaymentId);
                } else {
                    paymentToUpdate.setStatus(Constants.PAYMENT_STATUS_FAILED); // FAILED status
                    paymentToUpdate.setFailureReason(gatewayMessage);
                    paymentToUpdate.setCompletedAt(LocalDateTime.now());
                    logger.warn("❌ PAYMENT FAILED - Payment {} marked as FAILED: {}", paymentId, gatewayMessage);
                }
                
                paymentToUpdate = paymentWriteRepository.save(paymentToUpdate);
                logger.info("💾 PAYMENT DB UPDATED - Payment {} saved with status: {}", 
                           paymentId, paymentToUpdate.getStatus());
                
            } else {
                logger.error("❌ PAYMENT UPDATE ERROR - Payment {} not found for update", paymentId);
            }
        } catch (Exception e) {
            logger.error("❌ PAYMENT UPDATE ERROR - Failed to update payment {}: {}", paymentId, e.getMessage(), e);
        }
    }
    
    private void updatePaymentWithGatewayFailure(int paymentId, String failureReason) {
        Payment paymentToUpdate = paymentWriteRepository.findById(paymentId).orElse(null);
        if (paymentToUpdate != null) {
            paymentToUpdate.setStatus(Constants.PAYMENT_STATUS_FAILED); // FAILED status
            paymentToUpdate.setFailureReason(failureReason);
            paymentWriteRepository.save(paymentToUpdate);
        }
    }
    
    private void updateOrderWithPaymentSuccess(Integer orderId, String gatewayPaymentId) {
        try {
            logger.info("🔄 ORDER UPDATE - Updating order {} with payment success", orderId);
            
            Order order = orderWriteRepository.findById(orderId).orElse(null);
            if (order != null) {
                order.setPaidStatus(Constants.PAYMENT_STATUS_PAID);
                order.setPaymentReference(gatewayPaymentId);
                order.setStatus(Constants.ORDER_STATUS_PAID);
                
                order = orderWriteRepository.save(order);
                logger.info("💾 ORDER DB UPDATED - Order {} saved with paidStatus: {}, status: {}", 
                           orderId, order.getPaidStatus(), order.getStatus());
                
                // Create fulfillment for successful payment
                logger.info("📦 FULFILLMENT - Creating fulfillment for successful order: {}", orderId);
                createFulfillmentForOrder(order);
            } else {
                logger.error("❌ ORDER UPDATE ERROR - Order {} not found for payment update", orderId);
            }
        } catch (Exception e) {
            logger.error("❌ ORDER UPDATE ERROR - Failed to update order {} with payment success: {}", 
                        orderId, e.getMessage(), e);
        }
    }
    
    private void createFulfillmentForOrder(Order order) {
        try {
            logger.info("📦 FULFILLMENT - Starting fulfillment creation for order: {}", order.getOrderId());
            fulfillmentService.createFulfillmentForOrder(order);
            logger.info("✅ FULFILLMENT SUCCESS - Successfully triggered fulfillment creation for order: {}", order.getOrderId());
        } catch (Exception e) {
            logger.error("❌ FULFILLMENT ERROR - Failed to create fulfillment for order {}: {}", 
                        order.getOrderId(), e.getMessage(), e);
            // Don't throw exception here as payment was successful
        }
    }
    
    private PaymentResponseDto buildPaymentResponse(Payment payment) {
        PaymentResponseDto response = new PaymentResponseDto();
        response.setPaymentId(payment.getPaymentId());
        response.setSessionId(payment.getSessionId());
        response.setVmMchId(payment.getVmMchId());
        response.setOrderId(payment.getOrderId());
        response.setTotalAmount(payment.getTotalAmount());
        response.setStatus(payment.getStatus());
        response.setPaymentMode(payment.getPaymentMode());
        response.setTransactionReference(payment.getTransactionReference());
        response.setAttemptKey(payment.getAttemptKey());
        response.setGatewayPaymentId(payment.getGatewayPaymentId());
        response.setGatewayResponse(payment.getGatewayResponse());
        response.setFailureReason(payment.getFailureReason());
        response.setRefundAmount(payment.getRefundAmount());
        response.setRefundReference(payment.getRefundReference());
        response.setRetryCount(payment.getRetryCount());
        response.setNextRetryAt(payment.getNextRetryAt());
        response.setInitiatedAt(payment.getInitiatedAt());
        response.setCompletedAt(payment.getCompletedAt());
        response.setLastVerifiedAt(payment.getLastVerifiedAt());
        response.setCreatedAt(payment.getCreatedAt());
        response.setUpdatedOn(payment.getUpdatedOn());
        response.setMessage("Payment initiated successfully");
        return response;
    }
    
    private PaymentResponseDto createErrorResponse(String message) {
        PaymentResponseDto response = new PaymentResponseDto();
        response.setMessage(message);
        return response;
    }
    
    public PaymentResponseDto updatePaymentStatus(Integer paymentId, Integer status, String gatewayPaymentId, String gatewayResponse, String failureReason) {
        logger.info("Updating payment status for payment ID: {} to status: {}", paymentId, status);
        
        try {
            Payment payment = paymentWriteRepository.findById(paymentId).orElse(null);
            if (payment == null) {
                return createErrorResponse("Payment not found");
            }
            
            payment.setStatus(status);
            if (gatewayPaymentId != null) {
                payment.setGatewayPaymentId(gatewayPaymentId);
            }
            if (gatewayResponse != null) {
                payment.setGatewayResponse(gatewayResponse);
            }
            if (failureReason != null) {
                payment.setFailureReason(failureReason);
            }
            
            if (status.equals(Constants.PAYMENT_STATUS_PAID)) {
                payment.setCompletedAt(java.time.LocalDateTime.now());
            }
            
            payment = paymentWriteRepository.save(payment);
            logger.info("Successfully updated payment status for payment ID: {}", paymentId);
            
            return buildPaymentResponse(payment);
            
        } catch (Exception e) {
            logger.error("Failed to update payment status for payment ID: {}", paymentId, e);
            return createErrorResponse("Failed to update payment status: " + e.getMessage());
        }
    }
    
    public PaymentResponseDto processRefund(Integer paymentId, java.math.BigDecimal refundAmount, String refundReference) {
        logger.info("Processing refund for payment ID: {} with amount: {}", paymentId, refundAmount);
        
        try {
            Payment payment = paymentWriteRepository.findById(paymentId).orElse(null);
            if (payment == null) {
                return createErrorResponse("Payment not found");
            }
            
            if (!payment.getStatus().equals(Constants.PAYMENT_STATUS_PAID)) {
                return createErrorResponse("Payment must be in PAID status to process refund");
            }
            
            payment.setRefundAmount(refundAmount);
            if (refundReference != null) {
                payment.setRefundReference(refundReference);
            }
            payment.setStatus(Constants.PAYMENT_STATUS_REFUNDED);
            payment.setCompletedAt(java.time.LocalDateTime.now());
            
            payment = paymentWriteRepository.save(payment);
            logger.info("Successfully processed refund for payment ID: {}", paymentId);
            
            return buildPaymentResponse(payment);
            
        } catch (Exception e) {
            logger.error("Failed to process refund for payment ID: {}", paymentId, e);
            return createErrorResponse("Failed to process refund: " + e.getMessage());
        }
    }
}
