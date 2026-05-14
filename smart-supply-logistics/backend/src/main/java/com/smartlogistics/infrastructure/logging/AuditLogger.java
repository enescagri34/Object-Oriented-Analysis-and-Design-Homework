package com.smartlogistics.infrastructure.logging;

import com.smartlogistics.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * TASARIM DESENİ: Singleton (Spring Singleton Bean)
 * 
 * Amaç: Sistem genelinde kritik işlemlerin (audit log) tek bir merkezden, 
 * tutarlı bir şekilde kaydedilmesini sağlamaktır. Spring Framework 
 * tarafından yönetilen bu bileşen, varsayılan olarak 'Singleton' scope 
 * ile oluşturulur, böylece bellekten tasarruf edilir ve dosya/DB çakışmaları önlenir.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AuditLogger {

    private final AuditLogRepository auditLogRepository;

    public void log(String action, String detail) {
        log(action, detail, null, null);
    }

    public void log(String action, String detail, Long userId, String userRole) {
        try {
            AuditLog auditLog = AuditLog.builder()
                    .action(action)
                    .detail(detail)
                    .userId(userId)
                    .userRole(userRole)
                    .build();
            auditLogRepository.save(auditLog);
        } catch (Exception e) {
            log.error("Audit log kaydedilemedi. Action: {}, Detail: {}, Hata: {}", action, detail, e.getMessage());
        }
    }
}
