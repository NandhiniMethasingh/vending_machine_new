package com.vending.repository;

import com.vending.dto.CartResponseDto;
import com.vending.dto.CartItemDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;

@Repository
public class CartReadRepository {
    
    private final JdbcTemplate jdbcTemplate;
    
    @Autowired
    public CartReadRepository(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }
    
    public CartResponseDto findCartBySession(String sessionId) {
        String sql = """
            SELECT 
                c.crt_id as cartId,
                c.crt_session_id as sessionId,
                c.crt_vm_mch_id as vmMchId,
                c.crt_total_pieces as totalPieces,
                c.crt_total_amount as totalAmount,
                c.crt_status as status,
                c.crt_created_at as createdAt,
                c.crt_updated_on as updatedOn
            FROM tb_cart c
            WHERE c.crt_session_id = ? AND c.crt_status = 1
            LIMIT 1
            """;
        
        List<CartResponseDto> carts = jdbcTemplate.query(sql, new Object[]{sessionId}, (rs, rowNum) -> {
            CartResponseDto cart = new CartResponseDto();
            cart.setCartId(rs.getInt("cartId"));
            cart.setSessionId(rs.getString("sessionId"));
            cart.setVmMchId(rs.getInt("vmMchId"));
            cart.setTotalPieces(rs.getInt("totalPieces"));
            cart.setTotalAmount(rs.getBigDecimal("totalAmount"));
            cart.setStatus(rs.getInt("status"));
            cart.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            cart.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return cart;
        });
        
        if (carts.isEmpty()) {
            return null;
        }
        
        CartResponseDto cart = carts.get(0);
        
        // Fetch cart items
        String itemsSql = """
            SELECT 
                ci.cit_id as cartItemId,
                ci.cit_item_id as itemId,
                ci.cit_quantity as quantity,
                ci.cit_unit_price as unitPrice,
                ci.cit_tax_rate as taxRate,
                ci.cit_total_amount as totalAmount,
                i.item_name as itemName,
                i.item_description as itemDescription,
                i.item_image_url as itemImageUrl,
                i.item_category as itemCategory
            FROM tb_cart_items ci
            JOIN tb_items_mtr i ON ci.cit_item_id = i.item_id
            WHERE ci.cit_cart_id = ? AND ci.cit_status = 1
            ORDER BY ci.cit_id
            """;
        
        List<CartItemDto> items = jdbcTemplate.query(itemsSql, new Object[]{cart.getCartId()}, (rs, rowNum) -> {
            CartItemDto item = new CartItemDto();
            item.setCartItemId(rs.getInt("cartItemId"));
            item.setItemId(rs.getInt("itemId"));
            item.setQuantity(rs.getInt("quantity"));
            item.setUnitPrice(rs.getBigDecimal("unitPrice"));
            item.setTaxRate(rs.getBigDecimal("taxRate"));
            item.setTotalAmount(rs.getBigDecimal("totalAmount"));
            item.setItemName(rs.getString("itemName"));
            item.setItemDescription(rs.getString("itemDescription"));
            item.setItemImageUrl(rs.getString("itemImageUrl"));
            item.setItemCategory(rs.getInt("itemCategory"));
            return item;
        });
        
        cart.setItems(items);
        return cart;
    }
    
    public CartResponseDto findCartBySessionAndMachine(String sessionId, Integer vmMchId) {
        String sql = """
            SELECT 
                c.crt_id as cartId,
                c.crt_session_id as sessionId,
                c.crt_vm_mch_id as vmMchId,
                c.crt_total_pieces as totalPieces,
                c.crt_total_amount as totalAmount,
                c.crt_status as status,
                c.crt_created_at as createdAt,
                c.crt_updated_on as updatedOn
            FROM tb_cart c
            WHERE c.crt_session_id = ? AND c.crt_vm_mch_id = ? AND c.crt_status = 1
            LIMIT 1
            """;
        
        List<CartResponseDto> carts = jdbcTemplate.query(sql, new Object[]{sessionId, vmMchId}, (rs, rowNum) -> {
            CartResponseDto cart = new CartResponseDto();
            cart.setCartId(rs.getInt("cartId"));
            cart.setSessionId(rs.getString("sessionId"));
            cart.setVmMchId(rs.getInt("vmMchId"));
            cart.setTotalPieces(rs.getInt("totalPieces"));
            cart.setTotalAmount(rs.getBigDecimal("totalAmount"));
            cart.setStatus(rs.getInt("status"));
            cart.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            cart.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return cart;
        });
        
        if (carts.isEmpty()) {
            return null;
        }
        
        CartResponseDto cart = carts.get(0);
        
        // Fetch cart items
        String itemsSql = """
            SELECT 
                ci.cit_id as cartItemId,
                ci.cit_item_id as itemId,
                ci.cit_quantity as quantity,
                ci.cit_unit_price as unitPrice,
                ci.cit_tax_rate as taxRate,
                ci.cit_total_amount as totalAmount,
                i.item_name as itemName,
                i.item_description as itemDescription,
                i.item_image_url as itemImageUrl,
                i.item_category as itemCategory
            FROM tb_cart_items ci
            JOIN tb_items_mtr i ON ci.cit_item_id = i.item_id
            WHERE ci.cit_cart_id = ? AND ci.cit_status = 1
            ORDER BY ci.cit_id
            """;
        
        List<CartItemDto> items = jdbcTemplate.query(itemsSql, new Object[]{cart.getCartId()}, (rs, rowNum) -> {
            CartItemDto item = new CartItemDto();
            item.setCartItemId(rs.getInt("cartItemId"));
            item.setItemId(rs.getInt("itemId"));
            item.setQuantity(rs.getInt("quantity"));
            item.setUnitPrice(rs.getBigDecimal("unitPrice"));
            item.setTaxRate(rs.getBigDecimal("taxRate"));
            item.setTotalAmount(rs.getBigDecimal("totalAmount"));
            item.setItemName(rs.getString("itemName"));
            item.setItemDescription(rs.getString("itemDescription"));
            item.setItemImageUrl(rs.getString("itemImageUrl"));
            item.setItemCategory(rs.getInt("itemCategory"));
            return item;
        });
        
        cart.setItems(items);
        return cart;
    }
    
    public boolean existsActiveCart(String sessionId, Integer vmMchId) {
        String sql = """
            SELECT COUNT(*) FROM tb_cart 
            WHERE crt_session_id = ? AND crt_vm_mch_id = ? AND crt_status = 1
            """;
        Integer count = jdbcTemplate.queryForObject(sql, new Object[]{sessionId, vmMchId}, Integer.class);
        return count != null && count > 0;
    }
}
