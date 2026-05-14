package com.smartlogistics.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Sağlık kontrolü endpoint'i.
 *
 * Uygulamanın ayakta olup olmadığını kontrol etmek için kullanılır.
 * Tek sorumluluğu (SRP): API'nin çalışıp çalışmadığını raporlamaktır.
 */
@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = Map.of(
                "status", "UP",
                "message", "Smart Logistics API is running",
                "timestamp", LocalDateTime.now().toString()
        );
        return ResponseEntity.ok(response);
    }
}
