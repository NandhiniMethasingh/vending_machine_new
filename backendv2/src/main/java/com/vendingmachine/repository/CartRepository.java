package com.vendingmachine.repository;

import com.vendingmachine.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
    
    Optional<Cart> findByCrtSessionIdAndCrtMachineId(String crtSessionId, Integer crtMachineId);
    
    @Query("SELECT c FROM Cart c WHERE c.crtSessionId = :sessionId AND c.crtMachineId = :machineId AND c.crtStatus != 3")
    Optional<Cart> findActiveCartBySessionAndMachine(@Param("sessionId") String sessionId, 
                                                    @Param("machineId") Integer machineId);
}
