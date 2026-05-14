package com.smartlogistics.controller;

import com.smartlogistics.infrastructure.logging.AuditLog;
import com.smartlogistics.repository.AuditLogRepository;
import com.smartlogistics.security.AuthorizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuditLogController {

    private final AuditLogRepository auditLogRepository;
    private final AuthorizationService authorizationService;

    @GetMapping
    public ResponseEntity<List<AuditLog>> getLogs(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId
    ) {
        authorizationService.checkRole(role, userId, "ADMIN");
        List<AuditLog> logs = auditLogRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
        return ResponseEntity.ok(logs);
    }
}
