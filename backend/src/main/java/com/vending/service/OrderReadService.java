package com.vending.service;

import com.vending.dto.OrderResponseDto;
import com.vending.repository.OrderReadRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class OrderReadService {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderReadService.class);
    
    private final OrderReadRepository orderReadRepository;
    
    @Autowired
    public OrderReadService(OrderReadRepository orderReadRepository) {
        this.orderReadRepository = orderReadRepository;
    }
    
    public OrderResponseDto getOrderById(Integer orderId) {
        logger.info("Fetching order by ID: {}", orderId);
        
        try {
            if (orderId == null || orderId <= 0) {
                logger.warn("Invalid order ID: {}", orderId);
                return createErrorResponse("Invalid order ID");
            }
            
            OrderResponseDto order = orderReadRepository.findOrderById(orderId);
            
            if (order == null) {
                logger.info("Order not found with ID: {}", orderId);
                return createErrorResponse("Order not found");
            }
            
            order.setMessage("Order retrieved successfully");
            logger.info("Successfully retrieved order {} for session ID: {}", orderId, order.getSessionId());
            return order;
            
        } catch (Exception e) {
            logger.error("Error fetching order by ID: {}", orderId, e);
            return createErrorResponse("Failed to retrieve order");
        }
    }
    
    public List<OrderResponseDto> getOrdersBySession(String sessionId) {
        logger.info("Fetching orders for session ID: {}", sessionId);
        
        try {
            if (sessionId == null || sessionId.trim().isEmpty()) {
                logger.warn("Session ID is null or empty");
                return List.of();
            }
            
            List<OrderResponseDto> orders = orderReadRepository.findOrdersBySession(sessionId);
            
            logger.info("Found {} orders for session ID: {}", orders.size(), sessionId);
            return orders;
            
        } catch (Exception e) {
            logger.error("Error fetching orders for session ID: {}", sessionId, e);
            return List.of();
        }
    }
    
    public List<OrderResponseDto> getOrdersByMachine(Integer vmMchId) {
        logger.info("Fetching orders for machine ID: {}", vmMchId);
        
        try {
            if (vmMchId == null || vmMchId <= 0) {
                logger.warn("Invalid machine ID: {}", vmMchId);
                return List.of();
            }
            
            List<OrderResponseDto> orders = orderReadRepository.findOrdersByMachine(vmMchId);
            
            logger.info("Found {} orders for machine ID: {}", orders.size(), vmMchId);
            return orders;
            
        } catch (Exception e) {
            logger.error("Error fetching orders for machine ID: {}", vmMchId, e);
            return List.of();
        }
    }
    
    public OrderResponseDto getOrderByPaymentReference(String paymentReference) {
        logger.info("Fetching order by payment reference: {}", paymentReference);
        
        try {
            if (paymentReference == null || paymentReference.trim().isEmpty()) {
                logger.warn("Payment reference is null or empty");
                return createErrorResponse("Payment reference is required");
            }
            
            OrderResponseDto order = orderReadRepository.findOrderByPaymentReference(paymentReference);
            
            if (order == null) {
                logger.info("Order not found with payment reference: {}", paymentReference);
                return createErrorResponse("Order not found");
            }
            
            order.setMessage("Order retrieved successfully");
            logger.info("Successfully retrieved order {} for payment reference: {}", order.getOrderId(), paymentReference);
            return order;
            
        } catch (Exception e) {
            logger.error("Error fetching order by payment reference: {}", paymentReference, e);
            return createErrorResponse("Failed to retrieve order");
        }
    }
    
    private OrderResponseDto createErrorResponse(String message) {
        OrderResponseDto response = new OrderResponseDto();
        response.setMessage(message);
        return response;
    }
}
