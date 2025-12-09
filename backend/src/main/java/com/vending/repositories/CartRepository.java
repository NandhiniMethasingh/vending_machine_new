package com.vending.repositories;

import com.vending.models.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CartRepository extends JpaRepository<Cart, UUID> {
    
    @Query("SELECT c FROM Cart c WHERE c.userId = :userId AND c.machineId = :machineId")
    Optional<Cart> findByUserIdAndMachineId(@Param("userId") UUID userId, @Param("machineId") UUID machineId);
    
    boolean existsByUserIdAndMachineId(UUID userId, UUID machineId);
}
