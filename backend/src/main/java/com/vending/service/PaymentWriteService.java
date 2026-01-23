package com.vending.service;

import com.vending.dto.PaymentCreateRequest;
import com.vending.dto.PaymentResponseDto;
import com.vending.entity.Payment;
import com.vending.repository.PaymentWriteRepository;
import com.vending.utils.Constants;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class PaymentWriteService {
    
    private static final Logger logger = LoggerFactory.getLogger(PaymentWriteService.class);
    
    private final PaymentWriteRepository paymentWriteRepository;
    private final RestTemplate restTemplate;
    
    private final OrderReadService orderReadService;
    
    @Value("${spring.payment.gateway.url}${spring.payment.gateway.process-endpoint}")
    private String paymentGatewayUrl;
    
    @Autowired
    public PaymentWriteService(PaymentWriteRepository paymentWriteRepository, RestTemplate restTemplate, OrderReadService orderReadService) {
        this.paymentWriteRepository = paymentWriteRepository;
        this.restTemplate = restTemplate;
		this.orderReadService = orderReadService;
    }
    
    public PaymentResponseDto createPayment(PaymentCreateRequest request) {
        logger.info("Creating payment for session ID: {} and amount: {}", 
                   request.getSessionId(), request.getTotalAmount());
        
        try {
            // Generate unique attempt key if not provided
            String attemptKey = request.getAttemptKey();
            if (attemptKey == null || attemptKey.trim().isEmpty()) {
                attemptKey = UUID.randomUUID().toString();
            }
            
            // Check if attempt key already exists
            if (paymentWriteRepository.existsByAttemptKey(attemptKey)) {
                logger.warn("Attempt key already exists: {}", attemptKey);
                return createErrorResponse("Payment attempt already in progress");
            }
           BigDecimal totalAmount= orderReadService.getOrdersBySession(request.getSessionId()).get(0).getTotalAmount();
            
            // Create payment
            Payment payment = new Payment();
            payment.setSessionId(request.getSessionId());
            payment.setVmMchId(request.getVmMchId());
            payment.setOrderId(request.getOrderId());
            payment.setTotalAmount(totalAmount);
            payment.setStatus(request.getStatus());
            payment.setPaymentMode(request.getPaymentMode());
            payment.setTransactionReference(request.getTransactionReference());
            payment.setAttemptKey(attemptKey);
            payment.setGatewayPaymentId(request.getGatewayPaymentId());
            payment.setGatewayResponse(request.getGatewayResponse());
            payment.setFailureReason(request.getFailureReason());
            payment.setRefundAmount(request.getRefundAmount() != null ? request.getRefundAmount() : BigDecimal.ZERO);
            payment.setRefundReference(request.getRefundReference());
            payment.setRetryCount(0);
            payment.setInitiatedAt(LocalDateTime.now());
            
            payment = paymentWriteRepository.save(payment);
            
            logger.info("Successfully created payment {} for session ID: {} with attempt key: {}", 
                       payment.getPaymentId(), request.getSessionId(), attemptKey);
            
            // Call payment gateway asynchronously
            logger.info("Calling payment gateway for payment {}", payment.getPaymentId());
            final int paymentId = payment.getPaymentId();
            try {
                Map<String, Object> gatewayRequest = new HashMap<>();
                gatewayRequest.put("orderId", "ORD-" + payment.getOrderId());
                gatewayRequest.put("amount", payment.getTotalAmount());
                
                // Use a separate thread for gateway call to avoid blocking
                new Thread(() -> {
                    try {
                        Map<String, Object> gatewayResponse = restTemplate.postForObject(
                            paymentGatewayUrl, gatewayRequest, Map.class);
                        
                        if (gatewayResponse != null) {
                            Boolean success = (Boolean) gatewayResponse.get("success");
                            String gatewayPaymentId = (String) gatewayResponse.get("paymentId");
                            String gatewayMessage = (String) gatewayResponse.get("message");
                            
                            // Update payment with gateway response
                            Payment paymentToUpdate = paymentWriteRepository.findById(paymentId).orElse(null);
                            if (paymentToUpdate != null) {
                                paymentToUpdate.setGatewayPaymentId(gatewayPaymentId);
                                paymentToUpdate.setGatewayResponse(gatewayMessage);
                                paymentToUpdate.setStatus(Constants.PAYMENT_STATUS_INITIATED);
                                
                                if (success != null && success) {
                                    paymentToUpdate.setStatus(Constants.PAYMENT_STATUS_PAID); // PAID status
                                    paymentToUpdate.setCompletedAt(LocalDateTime.now());
                                    logger.info("Payment gateway processed payment {} successfully", paymentId);
                                } else {
                                    paymentToUpdate.setStatus(Constants.PAYMENT_STATUS_FAILED); // FAILED status
                                    paymentToUpdate.setFailureReason(gatewayMessage);
                                    paymentToUpdate.setCompletedAt(LocalDateTime.now());
                                    logger.warn("Payment gateway failed for payment {}: {}", paymentId, gatewayMessage);
                                }
                                
                                paymentWriteRepository.save(paymentToUpdate);
                            }
                        }
                    } catch (Exception gatewayException) {
                        logger.error("Payment gateway call failed for payment {}: {}", 
                                   paymentId, gatewayException.getMessage());
                        
                        // Update payment with gateway failure
                        Payment paymentToUpdate = paymentWriteRepository.findById(paymentId).orElse(null);
                        if (paymentToUpdate != null) {
                            paymentToUpdate.setStatus(Constants.PAYMENT_STATUS_FAILED); // PENDING status
                            paymentToUpdate.setFailureReason("Payment gateway unavailable");
                            paymentWriteRepository.save(paymentToUpdate);
                        }
                    }
                }).start();
                
            } catch (Exception e) {
                logger.error("Failed to initiate payment gateway call for payment {}", payment.getPaymentId());
            }
            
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
            
        } catch (Exception e) {
            logger.error("Failed to create payment for session ID: {} and amount: {}", 
                        request.getSessionId(), request.getTotalAmount(), e);
            return createErrorResponse("Failed to create payment: " + e.getMessage());
        }
    }
    
    public PaymentResponseDto updatePaymentStatus(Integer paymentId, Integer status, String gatewayPaymentId, 
                                               String gatewayResponse, String failureReason) {
        logger.info("Updating payment {} status to: {}", paymentId, status);
        
        try {
            Payment payment = paymentWriteRepository.findById(paymentId).orElse(null);
            
            if (payment == null) {
                logger.warn("Payment not found with ID: {}", paymentId);
                return createErrorResponse("Payment not found");
            }
            
            payment.setStatus(status);
            payment.setLastVerifiedAt(LocalDateTime.now());
            
            if (gatewayPaymentId != null && !gatewayPaymentId.trim().isEmpty()) {
                payment.setGatewayPaymentId(gatewayPaymentId);
            }
            
            if (gatewayResponse != null && !gatewayResponse.trim().isEmpty()) {
                payment.setGatewayResponse(gatewayResponse);
            }
            
            if (failureReason != null && !failureReason.trim().isEmpty()) {
                payment.setFailureReason(failureReason);
            }
            
            // Set completion time for successful/failed payments
            if (status == 1 || status == 3) { // Success or Failed
                payment.setCompletedAt(LocalDateTime.now());
            }
            
            // Set retry time for failed payments
            if (status == 3 && payment.getRetryCount() < 3) {
                payment.setRetryCount(payment.getRetryCount() + 1);
                payment.setNextRetryAt(LocalDateTime.now().plusMinutes(5 * payment.getRetryCount()));
            }
            
            payment = paymentWriteRepository.save(payment);
            
            logger.info("Successfully updated payment {} status to: {}", paymentId, status);
            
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
            response.setMessage("Payment status updated successfully");
            return response;
            
        } catch (Exception e) {
            logger.error("Failed to update payment {} status to: {}", paymentId, status, e);
            return createErrorResponse("Failed to update payment status");
        }
    }
    
    public PaymentResponseDto processRefund(Integer paymentId, BigDecimal refundAmount, String refundReference) {
        logger.info("Processing refund for payment {} amount: {}", paymentId, refundAmount);
        
        try {
            Payment payment = paymentWriteRepository.findById(paymentId).orElse(null);
            
            if (payment == null) {
                logger.warn("Payment not found with ID: {}", paymentId);
                return createErrorResponse("Payment not found");
            }
            
            if (payment.getStatus() != 1) { // Not successful
                logger.warn("Cannot refund payment {} with status: {}", paymentId, payment.getStatus());
                return createErrorResponse("Only successful payments can be refunded");
            }
            
            payment.setRefundAmount(refundAmount);
            payment.setRefundReference(refundReference);
            payment.setStatus(4); // Refunded status
            
            payment = paymentWriteRepository.save(payment);
            
            logger.info("Successfully processed refund for payment {} amount: {}", paymentId, refundAmount);
            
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
            response.setMessage("Refund processed successfully");
            return response;
            
        } catch (Exception e) {
            logger.error("Failed to process refund for payment {} amount: {}", paymentId, refundAmount, e);
            return createErrorResponse("Failed to process refund");
        }
    }
    
    private PaymentResponseDto createErrorResponse(String message) {
        PaymentResponseDto response = new PaymentResponseDto();
        response.setMessage(message);
        return response;
    }
}
