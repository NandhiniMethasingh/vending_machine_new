package com.vendingmachine.repository;

import com.vendingmachine.entity.TempUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TempUserRepository extends JpaRepository<TempUser, Long> {
    Optional<TempUser> findByTempSessionId(String tempSessionId);
    boolean existsByTempSessionId(String tempSessionId);
}
