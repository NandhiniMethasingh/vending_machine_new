package com.vending.service;

import com.vending.dto.PaymentResponseDto;
import com.vending.repository.PaymentReadRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class PaymentReadService {
    
    private static final Logger logger = LoggerFactory.getLogger(PaymentReadService.class);
    
    private final PaymentReadRepository paymentReadRepository;
    
    @Autowired
    public PaymentReadService(PaymentReadRepository paymentReadRepository) {
        this.paymentReadRepository = paymentReadRepository;
    }
    
    public PaymentResponseDto getPaymentById(Integer paymentId) {
        logger.info("Fetching payment by ID: {}", paymentId);
        
        try {
            if (paymentId == null || paymentId <= 0) {
                logger.warn("Invalid payment ID: {}", paymentId);
                return createErrorResponse("Invalid payment ID");
            }
            
            PaymentResponseDto payment = paymentReadRepository.findPaymentById(paymentId);
            
            if (payment == null) {
                logger.info("Payment not found with ID: {}", paymentId);
                return createErrorResponse("Payment not found");
            }
            
            payment.setMessage("Payment retrieved successfully");
            logger.info("Successfully retrieved payment {} for session ID: {}", paymentId, payment.getSessionId());
            return payment;
            
        } catch (Exception e) {
            logger.error("Error fetching payment by ID: {}", paymentId, e);
            return createErrorResponse("Failed to retrieve payment");
        }
    }
    
    public List<PaymentResponseDto> getPaymentsBySession(String sessionId) {
        logger.info("Fetching payments for session ID: {}", sessionId);
        
        try {
            if (sessionId == null || sessionId.trim().isEmpty()) {
                logger.warn("Session ID is null or empty");
                return List.of();
            }
            
            List<PaymentResponseDto> payments = paymentReadRepository.findPaymentsBySession(sessionId);
            
            logger.info("Found {} payments for session ID: {}", payments.size(), sessionId);
            return payments;
            
        } catch (Exception e) {
            logger.error("Error fetching payments for session ID: {}", sessionId, e);
            return List.of();
        }
    }
    
    public List<PaymentResponseDto> getPaymentsByOrder(Integer orderId) {
        logger.info("Fetching payments for order ID: {}", orderId);
        
        try {
            if (orderId == null || orderId <= 0) {
                logger.warn("Invalid order ID: {}", orderId);
                return List.of();
            }
            
            List<PaymentResponseDto> payments = paymentReadRepository.findPaymentsByOrder(orderId);
            
            logger.info("Found {} payments for order ID: {}", payments.size(), orderId);
            return payments;
            
        } catch (Exception e) {
            logger.error("Error fetching payments for order ID: {}", orderId, e);
            return List.of();
        }
    }
    
    public PaymentResponseDto getPaymentByAttemptKey(String attemptKey) {
        logger.info("Fetching payment by attempt key: {}", attemptKey);
        
        try {
            if (attemptKey == null || attemptKey.trim().isEmpty()) {
                logger.warn("Attempt key is null or empty");
                return createErrorResponse("Attempt key is required");
            }
            
            PaymentResponseDto payment = paymentReadRepository.findPaymentByAttemptKey(attemptKey);
            
            if (payment == null) {
                logger.info("Payment not found with attempt key: {}", attemptKey);
                return createErrorResponse("Payment not found");
            }
            
            payment.setMessage("Payment retrieved successfully");
            logger.info("Successfully retrieved payment {} for attempt key: {}", payment.getPaymentId(), attemptKey);
            return payment;
            
        } catch (Exception e) {
            logger.error("Error fetching payment by attempt key: {}", attemptKey, e);
            return createErrorResponse("Failed to retrieve payment");
        }
    }
    
    public List<PaymentResponseDto> getPendingRetryPayments() {
        logger.info("Fetching pending retry payments");
        
        try {
            List<PaymentResponseDto> payments = paymentReadRepository.findPendingRetryPayments();
            
            logger.info("Found {} pending retry payments", payments.size());
            return payments;
            
        } catch (Exception e) {
            logger.error("Error fetching pending retry payments", e);
            return List.of();
        }
    }
    
    private PaymentResponseDto createErrorResponse(String message) {
        PaymentResponseDto response = new PaymentResponseDto();
        response.setMessage(message);
        return response;
    }
}
