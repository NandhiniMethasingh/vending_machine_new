package com.vending.repository;

import com.vending.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
    
    List<CartItem> findByCartIdAndStatus(Integer cartId, Integer status);
    
    List<CartItem> findByCartId(Integer cartId);
    
    Optional<CartItem> findByCartIdAndItemIdAndStatus(Integer cartId, Integer itemId, Integer status);
    
    List<CartItem> findByCartIdAndItemIdInAndStatus(Integer cartId, List<Integer> itemIds, Integer status);
    
    @Modifying
    @Query("DELETE FROM CartItem ci WHERE ci.cartId = :cartId AND ci.itemId = :itemId AND ci.status = 1")
    void deleteByCartIdAndItemId(@Param("cartId") Integer cartId, @Param("itemId") Integer itemId);
    
    @Modifying
    @Query("DELETE FROM CartItem ci WHERE ci.cartId = :cartId AND ci.itemId IN :itemIds AND ci.status = 1")
    void deleteByCartIdAndItemIds(@Param("cartId") Integer cartId, @Param("itemIds") List<Integer> itemIds);
}
