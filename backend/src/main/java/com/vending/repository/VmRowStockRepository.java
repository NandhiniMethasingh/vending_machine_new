package com.vending.repository;

import com.vending.entity.VmRowStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VmRowStockRepository extends JpaRepository<VmRowStock, Integer> {
    
    Optional<VmRowStock> findByVmsVmiId(Integer vmiId);
}
