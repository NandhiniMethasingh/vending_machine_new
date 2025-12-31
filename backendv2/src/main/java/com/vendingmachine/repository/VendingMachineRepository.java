package com.vendingmachine.repository;

import com.vendingmachine.entity.VendingMachine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VendingMachineRepository extends JpaRepository<VendingMachine, Integer> {
    Optional<VendingMachine> findByMchSerialNumber(String mchSerialNumber);
}
