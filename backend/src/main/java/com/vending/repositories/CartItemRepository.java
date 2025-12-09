package com.vending.repositories;

import com.vending.models.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, UUID> {
    
    List<CartItem> findByCartId(UUID cartId);
    
    @Query("SELECT ci FROM CartItem ci JOIN FETCH ci.product WHERE ci.cartId = :cartId")
    List<CartItem> findByCartIdWithProduct(@Param("cartId") UUID cartId);
    
    Optional<CartItem> findByCartIdAndProductId(UUID cartId, UUID productId);
    
    void deleteByCartId(UUID cartId);
}
