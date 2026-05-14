package com.smartlogistics.controller;

import com.smartlogistics.domain.order.OrderStatus;
import com.smartlogistics.dto.request.CreateOrderRequest;
import com.smartlogistics.dto.response.OrderResponse;
import com.smartlogistics.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.smartlogistics.infrastructure.logging.AuditLogger;
import com.smartlogistics.security.AuthorizationService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;
    private final AuthorizationService authorizationService;
    private final AuditLogger auditLogger;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @Valid @RequestBody CreateOrderRequest request) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "ADMIN");
        OrderResponse response = orderService.createOrder(request);
        auditLogger.log("ORDER_CREATED", "Sipariş oluşturuldu: " + response.getOrderNumber(), userId, role);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long id) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "WAREHOUSE_STAFF", "COURIER", "ADMIN");
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping("/number/{orderNumber}")
    public ResponseEntity<OrderResponse> getOrderByOrderNumber(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable String orderNumber) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "WAREHOUSE_STAFF", "COURIER", "ADMIN");
        return ResponseEntity.ok(orderService.getOrderByOrderNumber(orderNumber));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<OrderResponse>> getOrdersByCustomerId(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long customerId) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "ADMIN");
        return ResponseEntity.ok(orderService.getOrdersByCustomerId(customerId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderResponse>> getOrdersByStatus(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable OrderStatus status) {
        authorizationService.checkRole(role, userId, "WAREHOUSE_STAFF", "ADMIN");
        return ResponseEntity.ok(orderService.getOrdersByStatus(status));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<OrderResponse> approveOrder(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long id) {
        authorizationService.checkRole(role, userId, "ADMIN");
        OrderResponse response = orderService.approveOrder(id);
        auditLogger.log("ORDER_APPROVED", "Sipariş onaylandı: " + response.getOrderNumber(), userId, role);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/start-preparing")
    public ResponseEntity<OrderResponse> startPreparing(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long id) {
        authorizationService.checkRole(role, userId, "WAREHOUSE_STAFF", "ADMIN");
        OrderResponse response = orderService.startPreparing(id);
        auditLogger.log("ORDER_PREPARING", "Sipariş hazırlanıyor: " + response.getOrderNumber(), userId, role);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/ship")
    public ResponseEntity<OrderResponse> shipOrder(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long id) {
        authorizationService.checkRole(role, userId, "COURIER", "ADMIN");
        OrderResponse response = orderService.shipOrder(id);
        auditLogger.log("ORDER_SHIPPED", "Sipariş kargoya verildi: " + response.getOrderNumber(), userId, role);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/deliver")
    public ResponseEntity<OrderResponse> deliverOrder(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long id) {
        authorizationService.checkRole(role, userId, "COURIER", "ADMIN");
        OrderResponse response = orderService.deliverOrder(id);
        auditLogger.log("ORDER_DELIVERED", "Sipariş teslim edildi: " + response.getOrderNumber(), userId, role);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long id) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "ADMIN");
        OrderResponse response = orderService.cancelOrder(id);
        auditLogger.log("ORDER_CANCELLED", "Sipariş iptal edildi: " + response.getOrderNumber(), userId, role);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<OrderResponse> returnOrder(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long id) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "ADMIN");
        OrderResponse response = orderService.returnOrder(id);
        auditLogger.log("ORDER_RETURNED", "Sipariş iade edildi: " + response.getOrderNumber(), userId, role);
        return ResponseEntity.ok(response);
    }
}
