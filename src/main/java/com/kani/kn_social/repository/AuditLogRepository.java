package com.kani.kn_social.repository;
import com.kani.kn_social.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    
}
