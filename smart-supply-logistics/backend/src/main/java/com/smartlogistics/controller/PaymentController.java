package com.smartlogistics.controller;

import com.smartlogistics.domain.payment.PaymentStatus;
import com.smartlogistics.dto.request.PaymentRequest;
import com.smartlogistics.dto.response.PaymentResponse;
import com.smartlogistics.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.smartlogistics.infrastructure.logging.AuditLogger;
import com.smartlogistics.security.AuthorizationService;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;
    private final AuthorizationService authorizationService;
    private final AuditLogger auditLogger;

    @PostMapping("/pay")
    public ResponseEntity<PaymentResponse> pay(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @Valid @RequestBody PaymentRequest request) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "ADMIN");
        PaymentResponse response = paymentService.pay(request);
        if (response.getStatus() == PaymentStatus.COMPLETED) {
            auditLogger.log("PAYMENT_COMPLETED", "Ödeme tamamlandı: " + response.getOrderNumber(), userId, role);
        } else {
            auditLogger.log("PAYMENT_FAILED", "Ödeme başarısız: " + response.getOrderNumber(), userId, role);
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<PaymentResponse> getPaymentByOrderId(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long orderId) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "ADMIN");
        return ResponseEntity.ok(paymentService.getPaymentByOrderId(orderId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<PaymentResponse>> getPaymentsByStatus(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable PaymentStatus status) {
        authorizationService.checkRole(role, userId, "ADMIN");
        return ResponseEntity.ok(paymentService.getPaymentsByStatus(status));
    }

    @PutMapping("/{paymentId}/refund")
    public ResponseEntity<PaymentResponse> refundPayment(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long paymentId) {
        authorizationService.checkRole(role, userId, "ADMIN");
        PaymentResponse response = paymentService.refundPayment(paymentId);
        auditLogger.log("PAYMENT_REFUNDED", "Ödeme iade edildi. ID: " + paymentId, userId, role);
        return ResponseEntity.ok(response);
    }
}
