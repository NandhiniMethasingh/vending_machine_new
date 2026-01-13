package com.vending.service;

import com.vending.dto.OrderCreateRequest;
import com.vending.dto.OrderResponseDto;
import com.vending.entity.Order;
import com.vending.entity.OrderItem;
import com.vending.repository.OrderItemWriteRepository;
import com.vending.repository.OrderWriteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class OrderWriteService {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderWriteService.class);
    
    private final OrderWriteRepository orderWriteRepository;
    private final OrderItemWriteRepository orderItemWriteRepository;
    
    @Autowired
    public OrderWriteService(OrderWriteRepository orderWriteRepository, 
                           OrderItemWriteRepository orderItemWriteRepository) {
        this.orderWriteRepository = orderWriteRepository;
        this.orderItemWriteRepository = orderItemWriteRepository;
    }
    
    public OrderResponseDto createOrder(OrderCreateRequest request) {
        logger.info("Creating order for session ID: {} and machine ID: {}", 
                   request.getSessionId(), request.getVmMchId());
        
        try {
            // Create order
            Order order = new Order();
            order.setSessionId(request.getSessionId());
            order.setVmMchId(request.getVmMchId());
            order.setCartId(request.getCartId());
            order.setPaidStatus(request.getPaidStatus());
            order.setTotalQuantity(request.getTotalQuantity());
            order.setTotalAmount(request.getTotalAmount());
            order.setStatus(request.getStatus());
            order.setPaymentReference(request.getPaymentReference());
            
            order = orderWriteRepository.save(order);
            
            // Create order items
            if (request.getItems() != null && !request.getItems().isEmpty()) {
                List<OrderItem> orderItems = new ArrayList<>();
                
                for (OrderCreateRequest.OrderItemRequest itemRequest : request.getItems()) {
                    OrderItem orderItem = new OrderItem();
                    orderItem.setOrderId(order.getOrderId()); // Now order.getOrderId() is available
                    orderItem.setItemId(itemRequest.getItemId());
                    orderItem.setItemStatus(itemRequest.getItemStatus());
                    orderItem.setUnitPrice(itemRequest.getUnitPrice());
                    orderItem.setTotalQuantity(itemRequest.getTotalQuantity());
                    orderItem.setTotalAmount(itemRequest.getTotalAmount());
                    
                    orderItems.add(orderItem);
                }
                
                orderItemWriteRepository.saveAll(orderItems);
                logger.info("Created {} items for order {}", orderItems.size(), order.getOrderId());
            }
            
            logger.info("Successfully created order {} for session ID: {}", order.getOrderId(), request.getSessionId());
            
            OrderResponseDto response = new OrderResponseDto();
            response.setOrderId(order.getOrderId());
            response.setSessionId(order.getSessionId());
            response.setVmMchId(order.getVmMchId());
            response.setCartId(order.getCartId());
            response.setPaidStatus(order.getPaidStatus());
            response.setTotalQuantity(order.getTotalQuantity());
            response.setTotalAmount(order.getTotalAmount());
            response.setStatus(order.getStatus());
            response.setPaymentReference(order.getPaymentReference());
            response.setItems(null); // items not loaded in write service
            response.setCreatedAt(order.getCreatedAt());
            response.setUpdatedOn(order.getUpdatedOn());
            response.setMessage("Order created successfully");
            return response;
            
        } catch (Exception e) {
            logger.error("Failed to create order for session ID: {} and machine ID: {}", 
                        request.getSessionId(), request.getVmMchId(), e);
            return createErrorResponse("Failed to create order");
        }
    }
    
    public OrderResponseDto updateOrderStatus(Integer orderId, Integer status) {
        logger.info("Updating order {} status to: {}", orderId, status);
        
        try {
            Order order = orderWriteRepository.findById(orderId).orElse(null);
            
            if (order == null) {
                logger.warn("Order not found with ID: {}", orderId);
                return createErrorResponse("Order not found");
            }
            
            order.setStatus(status);
            order = orderWriteRepository.save(order);
            
            logger.info("Successfully updated order {} status to: {}", orderId, status);
            
            return new OrderResponseDto(
                order.getOrderId(),
                order.getSessionId(),
                order.getVmMchId(),
                order.getCartId(),
                order.getPaidStatus(),
                order.getTotalQuantity(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getPaymentReference(),
                null, // items not loaded in write service
                order.getCreatedAt(),
                order.getUpdatedOn(),
                "Order status updated successfully"
            );
            
        } catch (Exception e) {
            logger.error("Failed to update order {} status to: {}", orderId, status, e);
            return createErrorResponse("Failed to update order status");
        }
    }
    
    public OrderResponseDto updatePaidStatus(Integer orderId, Integer paidStatus, String paymentReference) {
        logger.info("Updating order {} paid status to: {} with payment reference: {}", 
                   orderId, paidStatus, paymentReference);
        
        try {
            Order order = orderWriteRepository.findById(orderId).orElse(null);
            
            if (order == null) {
                logger.warn("Order not found with ID: {}", orderId);
                return createErrorResponse("Order not found");
            }
            
            order.setPaidStatus(paidStatus);
            if (paymentReference != null && !paymentReference.trim().isEmpty()) {
                order.setPaymentReference(paymentReference);
            }
            order = orderWriteRepository.save(order);
            
            logger.info("Successfully updated order {} paid status to: {}", orderId, paidStatus);
            
            OrderResponseDto response = new OrderResponseDto();
            response.setOrderId(order.getOrderId());
            response.setSessionId(order.getSessionId());
            response.setVmMchId(order.getVmMchId());
            response.setCartId(order.getCartId());
            response.setPaidStatus(order.getPaidStatus());
            response.setTotalQuantity(order.getTotalQuantity());
            response.setTotalAmount(order.getTotalAmount());
            response.setStatus(order.getStatus());
            response.setPaymentReference(order.getPaymentReference());
            response.setItems(null); // items not loaded in write service
            response.setCreatedAt(order.getCreatedAt());
            response.setUpdatedOn(order.getUpdatedOn());
            response.setMessage("Order paid status updated successfully");
            return response;
            
        } catch (Exception e) {
            logger.error("Failed to update order {} paid status to: {}", orderId, paidStatus, e);
            return createErrorResponse("Failed to update order paid status");
        }
    }
    
    public boolean deleteOrder(Integer orderId) {
        logger.info("Deleting order: {}", orderId);
        
        try {
            Order order = orderWriteRepository.findById(orderId).orElse(null);
            
            if (order == null) {
                logger.warn("Order not found with ID: {}", orderId);
                return false;
            }
            
            // Delete order items first
            orderItemWriteRepository.deleteByOrderId(orderId);
            
            // Delete order
            orderWriteRepository.delete(order);
            
            logger.info("Successfully deleted order: {}", orderId);
            return true;
            
        } catch (Exception e) {
            logger.error("Failed to delete order: {}", orderId, e);
            return false;
        }
    }
    
    private OrderResponseDto createErrorResponse(String message) {
        OrderResponseDto response = new OrderResponseDto();
        response.setMessage(message);
        return response;
    }
}
