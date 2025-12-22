package com.vendingmachine.repository;

import com.vendingmachine.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
    
    @Query("SELECT c FROM Cart c WHERE c.userId = :userId AND c.machineId = :machineId AND c.status = 1")
    Optional<Cart> findActiveCartByUserAndMachine(@Param("userId") Integer userId, @Param("machineId") Integer machineId);
    
    @Query("SELECT c FROM Cart c WHERE c.id = :cartId AND c.status = 1")
    Optional<Cart> findActiveCartById(@Param("cartId") Integer cartId);
    
    @Query("SELECT c FROM Cart c WHERE c.userId = :userId AND c.status = 1")
    Optional<Cart> findActiveCartByUser(@Param("userId") Integer userId);
}
