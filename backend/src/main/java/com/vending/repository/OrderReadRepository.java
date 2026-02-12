package com.vending.repository;

import com.vending.dto.OrderResponseDto;
import com.vending.dto.OrderItemDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;

@Repository
public class OrderReadRepository {
    
    private final JdbcTemplate jdbcTemplate;
    
    @Autowired
    public OrderReadRepository(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }
    
    public OrderResponseDto findOrderById(Integer orderId) {
        String sql = """
            SELECT 
                o.ord_id as orderId,
                o.ord_session_id as sessionId,
                o.ord_vm_mch_id as vmMchId,
                o.ord_cart_id as cartId,
                o.ord_paid_status as paidStatus,
                o.ord_total_quantity as totalQuantity,
                o.ord_total_amount as totalAmount,
                o.ord_status as status,
                o.ord_payment_reference as paymentReference,
                o.ord_created_at as createdAt,
                o.ord_updated_on as updatedOn
            FROM tb_orders o
            WHERE o.ord_id = ?
            """;
        
        List<OrderResponseDto> orders = jdbcTemplate.query(sql, new Object[]{orderId}, (rs, rowNum) -> {
            OrderResponseDto order = new OrderResponseDto();
            order.setOrderId(rs.getInt("orderId"));
            order.setSessionId(rs.getString("sessionId"));
            order.setVmMchId(rs.getInt("vmMchId"));
            order.setCartId(rs.getInt("cartId"));
            order.setPaidStatus(rs.getInt("paidStatus"));
            order.setTotalQuantity(rs.getInt("totalQuantity"));
            order.setTotalAmount(rs.getBigDecimal("totalAmount"));
            order.setStatus(rs.getInt("status"));
            order.setPaymentReference(rs.getString("paymentReference"));
            order.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            order.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return order;
        });
        
        if (orders.isEmpty()) {
            return null;
        }
        
        OrderResponseDto order = orders.get(0);
        
        // Fetch order items
        String itemsSql = """
            SELECT 
                oi.oit_id as orderItemId,
                oi.oit_item_id as itemId,
                oi.oit_item_status as itemStatus,
                oi.oit_unit_price as unitPrice,
                oi.oit_total_quantity as totalQuantity,
                oi.oit_total_amount as totalAmount,
                i.item_name as itemName,
                i.item_description as itemDescription,
                i.item_image_url as itemImageUrl,
                i.item_category as itemCategory,
                vmi.vmi_row_id as slotId,
                vmr.vm_row_number as rowNumber
            FROM tb_order_items oi
            JOIN tb_items_mtr i ON oi.oit_item_id = i.item_id
            LEFT JOIN tb_vm_row_item vmi ON i.item_id = vmi.vmi_item_id 
                AND vmi.vmi_vm_mch_id = (SELECT ord_vm_mch_id FROM tb_orders WHERE ord_id = ?)
            LEFT JOIN tb_vending_machine_row vmr ON vmi.vmi_row_id = vmr.vm_row_id
            WHERE oi.oit_order_id = ?
            ORDER BY oi.oit_id
            """;
        
        List<OrderItemDto> items = jdbcTemplate.query(itemsSql, new Object[]{orderId, orderId}, (rs, rowNum) -> {
            OrderItemDto item = new OrderItemDto();
            item.setOrderItemId(rs.getInt("orderItemId"));
            item.setItemId(rs.getInt("itemId"));
            item.setItemStatus(rs.getInt("itemStatus"));
            item.setUnitPrice(rs.getBigDecimal("unitPrice"));
            item.setTotalQuantity(rs.getInt("totalQuantity"));
            item.setTotalAmount(rs.getBigDecimal("totalAmount"));
            item.setItemName(rs.getString("itemName"));
            item.setItemDescription(rs.getString("itemDescription"));
            item.setItemImageUrl(rs.getString("itemImageUrl"));
            item.setItemCategory(rs.getInt("itemCategory"));
            item.setSlotId(rs.getInt("slotId"));
            item.setRowNumber(rs.getInt("rowNumber"));
            return item;
        });
        
        order.setItems(items);
        return order;
    }
    
    public List<OrderResponseDto> findOrdersBySession(String sessionId) {
        String sql = """
            SELECT 
                o.ord_id as orderId,
                o.ord_session_id as sessionId,
                o.ord_vm_mch_id as vmMchId,
                o.ord_cart_id as cartId,
                o.ord_paid_status as paidStatus,
                o.ord_total_quantity as totalQuantity,
                o.ord_total_amount as totalAmount,
                o.ord_status as status,
                o.ord_payment_reference as paymentReference,
                o.ord_created_at as createdAt,
                o.ord_updated_on as updatedOn
            FROM tb_orders o
            WHERE o.ord_session_id = ?
            ORDER BY o.ord_created_at DESC
            """;
        
        List<OrderResponseDto> orders = jdbcTemplate.query(sql, new Object[]{sessionId}, (rs, rowNum) -> {
            OrderResponseDto order = new OrderResponseDto();
            order.setOrderId(rs.getInt("orderId"));
            order.setSessionId(rs.getString("sessionId"));
            order.setVmMchId(rs.getInt("vmMchId"));
            order.setCartId(rs.getInt("cartId"));
            order.setPaidStatus(rs.getInt("paidStatus"));
            order.setTotalQuantity(rs.getInt("totalQuantity"));
            order.setTotalAmount(rs.getBigDecimal("totalAmount"));
            order.setStatus(rs.getInt("status"));
            order.setPaymentReference(rs.getString("paymentReference"));
            order.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            order.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return order;
        });
        
        // For each order, fetch items (optimized for performance)
        for (OrderResponseDto order : orders) {
            String itemsSql = """
                SELECT 
                    oi.oit_id as orderItemId,
                    oi.oit_item_id as itemId,
                    oi.oit_item_status as itemStatus,
                    oi.oit_unit_price as unitPrice,
                    oi.oit_total_quantity as totalQuantity,
                    oi.oit_total_amount as totalAmount,
                    i.item_name as itemName,
                    i.item_description as itemDescription,
                    i.item_image_url as itemImageUrl,
                    i.item_category as itemCategory,
                    vmi.vmi_row_id as slotId,
                    vmr.vm_row_number as rowNumber
                FROM tb_order_items oi
                JOIN tb_items_mtr i ON oi.oit_item_id = i.item_id
                LEFT JOIN tb_vm_row_item vmi ON i.item_id = vmi.vmi_item_id 
                    AND vmi.vmi_vm_mch_id = ?
                LEFT JOIN tb_vending_machine_row vmr ON vmi.vmi_row_id = vmr.vm_row_id
                WHERE oi.oit_order_id = ?
                ORDER BY oi.oit_id
                """;
            
            List<OrderItemDto> items = jdbcTemplate.query(itemsSql, new Object[]{order.getVmMchId(), order.getOrderId()}, (rs, rowNum) -> {
                OrderItemDto item = new OrderItemDto();
                item.setOrderItemId(rs.getInt("orderItemId"));
                item.setItemId(rs.getInt("itemId"));
                item.setItemStatus(rs.getInt("itemStatus"));
                item.setUnitPrice(rs.getBigDecimal("unitPrice"));
                item.setTotalQuantity(rs.getInt("totalQuantity"));
                item.setTotalAmount(rs.getBigDecimal("totalAmount"));
                item.setItemName(rs.getString("itemName"));
                item.setItemDescription(rs.getString("itemDescription"));
                item.setItemImageUrl(rs.getString("itemImageUrl"));
                item.setItemCategory(rs.getInt("itemCategory"));
                item.setSlotId(rs.getInt("slotId"));
                item.setRowNumber(rs.getInt("rowNumber"));
                return item;
            });
            
            order.setItems(items);
        }
        
        return orders;
    }
    
    public List<OrderResponseDto> findOrdersByMachine(Integer vmMchId) {
        String sql = """
            SELECT 
                o.ord_id as orderId,
                o.ord_session_id as sessionId,
                o.ord_vm_mch_id as vmMchId,
                o.ord_cart_id as cartId,
                o.ord_paid_status as paidStatus,
                o.ord_total_quantity as totalQuantity,
                o.ord_total_amount as totalAmount,
                o.ord_status as status,
                o.ord_payment_reference as paymentReference,
                o.ord_created_at as createdAt,
                o.ord_updated_on as updatedOn
            FROM tb_orders o
            WHERE o.ord_vm_mch_id = ?
            ORDER BY o.ord_created_at DESC
            """;
        
        return jdbcTemplate.query(sql, new Object[]{vmMchId}, (rs, rowNum) -> {
            OrderResponseDto order = new OrderResponseDto();
            order.setOrderId(rs.getInt("orderId"));
            order.setSessionId(rs.getString("sessionId"));
            order.setVmMchId(rs.getInt("vmMchId"));
            order.setCartId(rs.getInt("cartId"));
            order.setPaidStatus(rs.getInt("paidStatus"));
            order.setTotalQuantity(rs.getInt("totalQuantity"));
            order.setTotalAmount(rs.getBigDecimal("totalAmount"));
            order.setStatus(rs.getInt("status"));
            order.setPaymentReference(rs.getString("paymentReference"));
            order.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            order.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return order;
        });
    }
    
    public OrderResponseDto findOrderByPaymentReference(String paymentReference) {
        String sql = """
            SELECT 
                o.ord_id as orderId,
                o.ord_session_id as sessionId,
                o.ord_vm_mch_id as vmMchId,
                o.ord_cart_id as cartId,
                o.ord_paid_status as paidStatus,
                o.ord_total_quantity as totalQuantity,
                o.ord_total_amount as totalAmount,
                o.ord_status as status,
                o.ord_payment_reference as paymentReference,
                o.ord_created_at as createdAt,
                o.ord_updated_on as updatedOn
            FROM tb_orders o
            WHERE o.ord_payment_reference = ?
            LIMIT 1
            """;
        
        List<OrderResponseDto> orders = jdbcTemplate.query(sql, new Object[]{paymentReference}, (rs, rowNum) -> {
            OrderResponseDto order = new OrderResponseDto();
            order.setOrderId(rs.getInt("orderId"));
            order.setSessionId(rs.getString("sessionId"));
            order.setVmMchId(rs.getInt("vmMchId"));
            order.setCartId(rs.getInt("cartId"));
            order.setPaidStatus(rs.getInt("paidStatus"));
            order.setTotalQuantity(rs.getInt("totalQuantity"));
            order.setTotalAmount(rs.getBigDecimal("totalAmount"));
            order.setStatus(rs.getInt("status"));
            order.setPaymentReference(rs.getString("paymentReference"));
            order.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            order.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return order;
        });
        
        return orders.isEmpty() ? null : orders.get(0);
    }
}
