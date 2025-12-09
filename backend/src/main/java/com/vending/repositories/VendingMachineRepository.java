package com.vending.repositories;

import com.vending.models.VendingMachine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface VendingMachineRepository extends JpaRepository<VendingMachine, UUID> {
    
    Optional<VendingMachine> findBySecret(String secret);
    
    @Query("SELECT vm FROM VendingMachine vm WHERE vm.secret = :secret AND vm.status = 1")
    Optional<VendingMachine> findBySecretAndActive(@Param("secret") String secret);
    
    boolean existsBySecret(String secret);
}
