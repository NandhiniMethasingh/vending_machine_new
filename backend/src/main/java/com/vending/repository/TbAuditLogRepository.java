package com.vending.repository;

import com.vending.entity.TbAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TbAuditLogRepository
        extends JpaRepository<TbAuditLog, Integer> {
}
