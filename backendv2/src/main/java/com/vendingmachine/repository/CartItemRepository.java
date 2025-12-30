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
    
    List<CartItem> findByCitCartId(Integer citCartId);
    
    Optional<CartItem> findByCitCartIdAndCitItemId(Integer citCartId, Integer citItemId);
    
    @Query("SELECT ci FROM CartItem ci WHERE ci.citCartId = :cartId")
    List<CartItem> findCartItemsByCartId(@Param("cartId") Integer cartId);
}
