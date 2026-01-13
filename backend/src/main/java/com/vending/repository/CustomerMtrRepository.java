package com.vending.repository;

import com.vending.entity.CustomerMtr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerMtrRepository extends JpaRepository<CustomerMtr, String> {
    Optional<CustomerMtr> findByCusEmailId(String email);
    Optional<CustomerMtr> findByCusPhone(String phone);
}
