package com.vending.service;

import com.vending.dto.DispenseRequestDto;
import com.vending.dto.DispenseResponseDto;
import com.vending.dto.VendRequestDto;
import com.vending.entity.*;
import com.vending.repository.*;
import com.vending.websocket.RawVendingWebSocketHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



@Service
@Transactional
public class DispenseService {
    
    private static final Logger logger = LoggerFactory.getLogger(DispenseService.class);
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private OrderItemRepository orderItemRepository;
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private VmRowItemRepository vmRowItemRepository;
    
    @Autowired
    private VmRowStockRepository vmRowStockRepository;
    
    @Autowired
    private VendingMachineRowRepository vendingMachineRowRepository;
    
    @Autowired
    private RawVendingWebSocketHandler webSocketHandler;
    
    public DispenseResponseDto processDispense(DispenseRequestDto request) {
        logger.info("Processing dispense request for order: {} machine: {} session: {}", 
                   request.getOrderId(), request.getVmMchId(), request.getSessionId());
        
        try {
            // 1. Validate order exists and belongs to session
            Order order = validateOrder(request.getOrderId(), request.getSessionId(), request.getVmMchId());
            
            // 2. Validate payment is successful
            validatePayment(order.getOrderId(), request.getPaymentReference());
            
            // 3. Check if machine is connected via WebSocket
            if (!webSocketHandler.isMachineConnected(request.getVmMchId().toString())) {
                return createErrorResponse(request, "Machine not connected: " + request.getVmMchId());
            }
            
            // 4. Get order items and validate stock availability
            List<OrderItem> orderItems = orderItemRepository.findByOrderId(order.getOrderId());
            List<DispenseResponseDto.DispenseItemDto> dispenseItems = new ArrayList<>();
            
            for (OrderItem orderItem : orderItems) {
                DispenseResponseDto.DispenseItemDto dispenseItem = validateAndPrepareDispenseItem(
                    orderItem, request.getVmMchId());
                dispenseItems.add(dispenseItem);
                
                // Check if any item has insufficient stock
                if (!dispenseItem.getStockAvailable()) {
                    return createErrorResponse(request, "Insufficient stock for item: " + orderItem.getItemId());
                }
            }
            
            // 5. Send dispense command to machine via WebSocket
            boolean dispenseSent = sendDispenseCommand(request.getVmMchId().toString(), dispenseItems);
            if (!dispenseSent) {
                return createErrorResponse(request, "Failed to send dispense command to machine");
            }
            
            // 6. Build success response
            DispenseResponseDto response = new DispenseResponseDto();
            response.setOrderId(order.getOrderId());
            response.setSessionId(order.getSessionId());
            response.setVmMchId(order.getVmMchId());
            response.setPaymentReference(request.getPaymentReference());
            response.setStatus("DISPENSE_INITIATED");
            response.setMessage("Dispense command sent to machine successfully");
            response.setItems(dispenseItems);
            response.setProcessedAt(LocalDateTime.now());
            
            logger.info("Dispense processed successfully for order: {}", order.getOrderId());
            return response;
            
        } catch (Exception e) {
            logger.error("Error processing dispense for order: {}", request.getOrderId(), e);
            return createErrorResponse(request, "Dispense processing failed: " + e.getMessage());
        }
    }
    
    private Order validateOrder(Integer orderId, String sessionId, Integer vmMchId) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
        
        if (!sessionId.equals(order.getSessionId())) {
            throw new IllegalArgumentException("Order session mismatch");
        }
        
        if (!vmMchId.equals(order.getVmMchId())) {
            throw new IllegalArgumentException("Order machine mismatch");
        }
        
        return order;
    }
    
    private void validatePayment(Integer orderId, String paymentReference) {
        Payment payment = paymentRepository.findByOrderIdAndTransactionReference(orderId, paymentReference)
            .orElseThrow(() -> new IllegalArgumentException("Payment not found or reference mismatch"));
        
        if (!payment.getStatus().equals(3)) { // Assuming 3 = PAID status
            throw new IllegalArgumentException("Payment not successful. Status: " + payment.getStatus());
        }
    }
    
    private DispenseResponseDto.DispenseItemDto validateAndPrepareDispenseItem(OrderItem orderItem, Integer vmMchId) {
        DispenseResponseDto.DispenseItemDto dispenseItem = new DispenseResponseDto.DispenseItemDto();
        dispenseItem.setItemId(orderItem.getItemId());
        dispenseItem.setQuantity(orderItem.getTotalQuantity());
        
        //// Find vm row item for this machine and item
        VmRowItem vmRowItem = vmRowItemRepository.findByVmiVmMchIdAndVmiRowId(vmMchId, orderItem.getItemId())
            .orElseThrow(() -> new IllegalArgumentException("Item " + orderItem.getItemId() + " not found in machine " + vmMchId));
        
        dispenseItem.setRowId(vmRowItem.getVmiRowId());
        
        // Get slot number from vending machine row
        VendingMachineRow vmRow = vendingMachineRowRepository
            .findByVmRowVmMchIdAndVmRowId(vmMchId, vmRowItem.getVmiRowId())
            .orElseThrow(() -> new IllegalArgumentException("Row " + vmRowItem.getVmiRowId() + " not found for machine " + vmMchId));
        
        dispenseItem.setSlotNumber(vmRow.getVmRowNumber());
        
        // Check stock availability
        VmRowStock stock = vmRowStockRepository.findByVmsVmiId(vmRowItem.getVmiId())
            .orElseThrow(() -> new IllegalArgumentException("Stock information not found for item " + orderItem.getItemId()));
        
        boolean stockAvailable = stock.getVmsQuantity() >= orderItem.getTotalQuantity();
        dispenseItem.setStockAvailable(stockAvailable);
        dispenseItem.setStatus(stockAvailable ? "READY_TO_DISPENSE" : "INSUFFICIENT_STOCK");
        
        return dispenseItem;
    }
    
    private boolean sendDispenseCommand(String machineId, List<DispenseResponseDto.DispenseItemDto> dispenseItems) {
        try {
            // Convert to VendRequestDto format for WebSocket
            List<VendRequestDto> vendRequests = new ArrayList<>();
            for (DispenseResponseDto.DispenseItemDto item : dispenseItems) {
                VendRequestDto vendRequest = new VendRequestDto();
                vendRequest.setSlotId(item.getSlotNumber());
                vendRequest.setQuantity(item.getQuantity());
                vendRequests.add(vendRequest);
            }
            
            logger.info("Sending dispense command to machine {} with {} items", machineId, vendRequests.size());
            return webSocketHandler.sendVendRequest(machineId, vendRequests);
            
        } catch (Exception e) {
            logger.error("Failed to send dispense command to machine {}: {}", machineId, e.getMessage());
            return false;
        }
    }
    
    private DispenseResponseDto createErrorResponse(DispenseRequestDto request, String errorMessage) {
        DispenseResponseDto response = new DispenseResponseDto();
        response.setOrderId(request.getOrderId());
        response.setSessionId(request.getSessionId());
        response.setVmMchId(request.getVmMchId());
        response.setPaymentReference(request.getPaymentReference());
        response.setStatus("ERROR");
        response.setMessage(errorMessage);
        response.setProcessedAt(LocalDateTime.now());
        return response;
    }
}
