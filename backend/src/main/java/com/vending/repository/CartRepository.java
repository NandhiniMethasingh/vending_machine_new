package com.vending.repository;

import com.vending.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
    
    Optional<Cart> findBySessionIdAndVmMchIdAndStatus(String sessionId, Integer vmMchId, Integer status);
    
    Optional<Cart> findByCartIdAndStatus(Integer cartId, Integer status);
    
    List<Cart> findBySessionId(String sessionId);
    
    boolean existsBySessionId(String sessionId);
    
    @Query("SELECT c FROM Cart c WHERE c.sessionId = :sessionId AND c.vmMchId = :vmMchId AND c.status = 1")
    Optional<Cart> findActiveCartBySessionAndMachine(@Param("sessionId") String sessionId, @Param("vmMchId") Integer vmMchId);
    
    boolean existsBySessionIdAndVmMchIdAndStatus(String sessionId, Integer vmMchId, Integer status);
}
