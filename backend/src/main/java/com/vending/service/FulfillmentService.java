package com.vending.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vending.entity.Fulfillment;
import com.vending.entity.FulfillmentItem;
import com.vending.entity.Order;
import com.vending.entity.OrderItem;
import com.vending.entity.VmRowItem;
import com.vending.repository.FulfillmentItemRepository;
import com.vending.repository.FulfillmentRepository;
import com.vending.repository.OrderItemRepository;
import com.vending.repository.VmRowItemRepository;
import com.vending.utils.Constants;

@Service
@Transactional
public class FulfillmentService {
    
    private static final Logger logger = LoggerFactory.getLogger(FulfillmentService.class);
    
    private final FulfillmentRepository fulfillmentRepository;
    private final FulfillmentItemRepository fulfillmentItemRepository;
    private final OrderItemRepository orderItemRepository;
    private final VmRowItemRepository vmRowItemRepository;
    
    @Autowired
    public FulfillmentService(FulfillmentRepository fulfillmentRepository,
                            FulfillmentItemRepository fulfillmentItemRepository,
                            OrderItemRepository orderItemRepository,
                            VmRowItemRepository vmRowItemRepository) {
        this.fulfillmentRepository = fulfillmentRepository;
        this.fulfillmentItemRepository = fulfillmentItemRepository;
        this.orderItemRepository = orderItemRepository;
        this.vmRowItemRepository = vmRowItemRepository;
    }
    
    public void createFulfillmentForOrder(Order order) {
        try {
            logger.info("📦 FULFILLMENT CREATE - Creating fulfillment for order: {}", order.getOrderId());
            
            // 1. Create fulfillment record
            Fulfillment fulfillment = new Fulfillment();
            fulfillment.setOrderId(order.getOrderId());
            fulfillment.setVmMchId(order.getVmMchId());
            fulfillment.setStatus(Constants.ORDER_STATUS_PROCESSING); // PROCESSING status
            fulfillment.setInitiatedAt(LocalDateTime.now());
            fulfillment.setCompletedAt(null);
            
            fulfillment = fulfillmentRepository.save(fulfillment);
            logger.info("💾 FULFILLMENT DB SAVED - Created fulfillment record: {} for order: {}", 
                       fulfillment.getFflId(), order.getOrderId());
            
            // 2. Get order items
            List<OrderItem> orderItems = orderItemRepository.findByOrderId(order.getOrderId());
            logger.info("📦 FULFILLMENT ITEMS - Found {} order items for order: {}", 
                       orderItems.size(), order.getOrderId());
            
            // 3. Create fulfillment items for each order item
            for (OrderItem orderItem : orderItems) {
                createFulfillmentItem(fulfillment, orderItem);
            }
            
            logger.info("✅ FULFILLMENT COMPLETE - Successfully created fulfillment for order: {} with {} items", 
                       order.getOrderId(), orderItems.size());
            
        } catch (Exception e) {
            logger.error("❌ FULFILLMENT ERROR - Failed to create fulfillment for order {}: {}", 
                        order.getOrderId(), e.getMessage(), e);
            throw new RuntimeException("Fulfillment creation failed", e);
        }
    }
    
    private void createFulfillmentItem(Fulfillment fulfillment, OrderItem orderItem) {
        try {
            logger.info("📦 FULFILLMENT ITEM - Creating fulfillment item for order {} item {}", 
                       fulfillment.getOrderId(), orderItem.getItemId());
            
            //// Find the vending machine row item for this order item
            VmRowItem vmRowItem = vmRowItemRepository.findByVmiVmMchIdAndVmiRowId(
                fulfillment.getVmMchId(), orderItem.getItemId())
                .orElseThrow(() -> new RuntimeException(
                    "Item " + orderItem.getItemId() + " not found in machine " + fulfillment.getVmMchId()));
            
            logger.info("📦 FULFILLMENT ITEM - Found item {} in row {} for machine {}", 
                       orderItem.getItemId(), vmRowItem.getVmiRowId(), fulfillment.getVmMchId());
            
            // Create fulfillment item
            FulfillmentItem fulfillmentItem = new FulfillmentItem();
            fulfillmentItem.setFflId(fulfillment.getFflId());
            fulfillmentItem.setVmMchId(fulfillment.getVmMchId());
            fulfillmentItem.setRowId(vmRowItem.getVmiRowId());
            fulfillmentItem.setItemId(orderItem.getItemId());
            fulfillmentItem.setQuantity(orderItem.getTotalQuantity());
            fulfillmentItem.setRequestedQty(orderItem.getTotalQuantity());
            fulfillmentItem.setDeliveredQty(0); // Initially 0, will be updated during dispensing
            
            fulfillmentItem = fulfillmentItemRepository.save(fulfillmentItem);
            logger.info("💾 FULFILLMENT ITEM DB SAVED - Created fulfillment item: {} for order {} item {} row {}", 
                       fulfillmentItem.getFfliId(), fulfillment.getOrderId(), orderItem.getItemId(), vmRowItem.getVmiRowId());
            
        } catch (Exception e) {
            logger.error("❌ FULFILLMENT ITEM ERROR - Failed to create fulfillment item for order {} item {}: {}", 
                        fulfillment.getOrderId(), orderItem.getItemId(), e.getMessage(), e);
            throw e;
        }
    }
}
