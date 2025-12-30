package com.vendingmachine.repository;

import com.vendingmachine.entity.TempUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TempUserRepository extends JpaRepository<TempUser, Long> {
    
    Optional<TempUser> findBySessionId(String sessionId);
    
    Optional<TempUser> findByDeviceId(String deviceId);
    
    Optional<TempUser> findByEmail(String email);
    
    @Query("SELECT t FROM TempUser t WHERE t.deviceId = :deviceId OR t.email = :email")
    java.util.List<TempUser> findByDeviceIdOrEmail(String deviceId, String email);
}
