package com.vending.repository;

import com.vending.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    
    Optional<User> findByUserEmailId(String userEmailId);
    Optional<User> findByUserMobile(String userMobile);
}
