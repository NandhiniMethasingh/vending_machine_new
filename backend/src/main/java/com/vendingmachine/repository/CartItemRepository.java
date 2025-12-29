package com.vendingmachine.repository;

import com.vendingmachine.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
    
    List<CartItem> findByCartId(Integer cartId);
    
    @Query("SELECT ci FROM CartItem ci WHERE ci.cartId = :cartId AND ci.itemId = :itemId")
    Optional<CartItem> findByCartIdAndItemId(@Param("cartId") Integer cartId, @Param("itemId") Integer itemId);
    
    @Query("SELECT ci FROM CartItem ci WHERE ci.cartId = :cartId")
    List<CartItem> findCartItemsByCartId(@Param("cartId") Integer cartId);
}
