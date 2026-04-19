package com.kani.kn_social.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.kani.kn_social.entity.AuditLog;
import com.kani.kn_social.repository.AuditLogRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class AuditService {
    private final AuditLogRepository auditLogRepository;

    public void log(String email, String action, String ip) {

        AuditLog log = AuditLog.builder()
                .email(email)
                .action(action)
                .ip(ip)
                .createdAt(LocalDateTime.now())
                .build();

        auditLogRepository.save(log);
    }
}
