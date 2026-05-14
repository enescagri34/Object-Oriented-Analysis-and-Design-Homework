package com.smartlogistics.controller;

import com.smartlogistics.dto.request.LoginRequest;
import com.smartlogistics.dto.response.LoginResponse;
import com.smartlogistics.infrastructure.logging.AuditLogger;
import com.smartlogistics.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;
    private final AuditLogger auditLogger;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            LoginResponse response = authService.login(request);
            auditLogger.log("LOGIN_SUCCESS", "Kullanıcı giriş yaptı: " + request.getEmail(), response.getId(), response.getRole());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            auditLogger.log("LOGIN_FAILED", "Başarısız giriş denemesi: " + request.getEmail());
            throw e;
        }
    }
}
