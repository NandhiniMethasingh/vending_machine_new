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
import com.vending.repository.PaymentWriteRepository;
import com.vending.repository.OrderWriteRepository;
import com.vending.service.FulfillmentService;
import com.vending.utils.Constants;

@Service
@Transactional
public class PaymentWriteService {
    
    private static final Logger logger = LoggerFactory.getLogger(PaymentWriteService.class);
    
    private final PaymentWriteRepository paymentWriteRepository;
    private final OrderWriteRepository orderWriteRepository;
    private final FulfillmentService fulfillmentService;
    private final RestTemplate restTemplate;
    
    @Value("${payment.gateway.url:http://localhost:8081}")
    private String paymentGatewayUrl;
    
    @Value("${payment.gateway.process-endpoint:/api/v1/payment/process}")
    private String paymentProcessEndpoint;
    
    @Autowired
    public PaymentWriteService(PaymentWriteRepository paymentWriteRepository, OrderWriteRepository orderWriteRepository, FulfillmentService fulfillmentService, RestTemplate restTemplate) {
        this.paymentWriteRepository = paymentWriteRepository;
        this.orderWriteRepository = orderWriteRepository;
        this.fulfillmentService = fulfillmentService;
        this.restTemplate = restTemplate;
    }
    
    public PaymentResponseDto createPayment(PaymentCreateRequest request) {
        logger.info("Creating payment for session ID: {} and order ID: {}", 
                   request.getSessionId(), request.getOrderId());
        
        try {
            // 1. Validate sessionId exists in tb_cart (foreign key constraint)
            if (!isSessionValid(request.getSessionId())) {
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
            
            payment = paymentWriteRepository.save(payment);
            logger.info("Successfully created payment with ID: {}", payment.getPaymentId());
            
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
        return paymentWriteRepository.existsBySessionId(sessionId);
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
                
                // Get payment details for amount
                Payment payment = paymentWriteRepository.findById(paymentId).orElse(null);
                if (payment == null) {
                    logger.error("Payment not found for gateway call: {}", paymentId);
                    return;
                }
                
                // Prepare payment gateway request
                Map<String, Object> gatewayRequest = new HashMap<>();
                gatewayRequest.put("orderId", "ORD-" + payment.getOrderId());
                gatewayRequest.put("amount", payment.getTotalAmount().toString()); // Use actual order amount
                gatewayRequest.put("currency", "INR");
                gatewayRequest.put("paymentMethod", "credit_card");
                gatewayRequest.put("customerEmail", "test@example.com");
                gatewayRequest.put("customerPhone", "9876543210");
                gatewayRequest.put("description", "Vending Machine Purchase");
                
                // Call payment gateway
                String gatewayUrl = paymentGatewayUrl + paymentProcessEndpoint;
                Map<String, Object> gatewayResponse = restTemplate.postForObject(gatewayUrl, gatewayRequest, Map.class);
                
                if (gatewayResponse != null) {
                    Boolean success = (Boolean) gatewayResponse.get("success");
                    String gatewayPaymentId = (String) gatewayResponse.get("paymentId");
                    String gatewayMessage = (String) gatewayResponse.get("message");
                    
                    // Update payment with gateway response
                    updatePaymentWithGatewayResponse(paymentId, success, gatewayPaymentId, gatewayMessage);
                }
            } catch (Exception gatewayException) {
                logger.error("Payment gateway call failed for payment {}: {}", 
                           paymentId, gatewayException.getMessage());
                
                // Update payment with gateway failure
                updatePaymentWithGatewayFailure(paymentId, "Payment gateway unavailable");
            }
        }).start();
    }
    
    private void updatePaymentWithGatewayResponse(int paymentId, Boolean success, String gatewayPaymentId, String gatewayMessage) {
        Payment paymentToUpdate = paymentWriteRepository.findById(paymentId).orElse(null);
        if (paymentToUpdate != null) {
            paymentToUpdate.setGatewayPaymentId(gatewayPaymentId);
            paymentToUpdate.setGatewayResponse(gatewayMessage);
            
            if (success != null && success) {
                paymentToUpdate.setStatus(Constants.PAYMENT_STATUS_PAID); // PAID status
                paymentToUpdate.setCompletedAt(LocalDateTime.now());
                logger.info("Payment gateway processed payment {} successfully", paymentId);
                
                // Update order with payment success
                updateOrderWithPaymentSuccess(paymentToUpdate.getOrderId(), gatewayPaymentId);
            } else {
                paymentToUpdate.setStatus(Constants.PAYMENT_STATUS_FAILED); // FAILED status
                paymentToUpdate.setFailureReason(gatewayMessage);
                paymentToUpdate.setCompletedAt(LocalDateTime.now());
                logger.warn("Payment gateway failed for payment {}: {}", paymentId, gatewayMessage);
            }
            
            paymentWriteRepository.save(paymentToUpdate);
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
            Order order = orderWriteRepository.findById(orderId).orElse(null);
            if (order != null) {
                order.setPaidStatus(Constants.PAYMENT_STATUS_PAID);
                order.setPaymentReference(gatewayPaymentId);
                order.setStatus(Constants.ORDER_STATUS_PAID);
                orderWriteRepository.save(order);
                
                logger.info("Updated order {} with payment success", orderId);
                
                // Create fulfillment for successful payment
                createFulfillmentForOrder(order);
            }
        } catch (Exception e) {
            logger.error("Failed to update order {} with payment success: {}", orderId, e.getMessage());
        }
    }
    
    private void createFulfillmentForOrder(Order order) {
        try {
            fulfillmentService.createFulfillmentForOrder(order);
            logger.info("Successfully triggered fulfillment creation for order: {}", order.getOrderId());
        } catch (Exception e) {
            logger.error("Failed to create fulfillment for order {}: {}", order.getOrderId(), e.getMessage());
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
