package com.smartlogistics.security;

import com.smartlogistics.exception.BusinessException;
import com.smartlogistics.infrastructure.logging.AuditLogger;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
@RequiredArgsConstructor
public class AuthorizationService {

    private final AuditLogger auditLogger;

    public void checkRole(String userRole, Long userId, String... allowedRoles) {
        if (userRole == null || userRole.trim().isEmpty()) {
            auditLogger.log("ACCESS_DENIED", "Yetkisiz erişim denemesi (Role Yok)", userId, userRole);
            throw new BusinessException("Bu işlem için giriş yapmanız gerekmektedir.");
        }

        boolean hasRole = Arrays.stream(allowedRoles)
                .anyMatch(role -> role.equalsIgnoreCase(userRole));

        if (!hasRole) {
            auditLogger.log("ACCESS_DENIED", "Yetkisiz erişim denemesi. İstenen rol: " + Arrays.toString(allowedRoles), userId, userRole);
            throw new BusinessException("Bu işlem için yetkiniz bulunmamaktadır.");
        }
    }
}
