package com.smartlogistics.controller;

import com.smartlogistics.domain.shipping.ShipmentStatus;
import com.smartlogistics.dto.request.CreateShipmentRequest;
import com.smartlogistics.dto.response.ShipmentResponse;
import com.smartlogistics.service.ShipmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.smartlogistics.infrastructure.logging.AuditLogger;
import com.smartlogistics.security.AuthorizationService;

@RestController
@RequestMapping("/api/shipments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ShipmentController {

    private final ShipmentService shipmentService;
    private final AuthorizationService authorizationService;
    private final AuditLogger auditLogger;

    @PostMapping
    public ResponseEntity<ShipmentResponse> createShipment(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @Valid @RequestBody CreateShipmentRequest request) {
        authorizationService.checkRole(role, userId, "COURIER", "ADMIN");
        ShipmentResponse response = shipmentService.createShipment(request);
        auditLogger.log("SHIPMENT_CREATED", "Kargo oluşturuldu: " + response.getTrackingNumber(), userId, role);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ShipmentResponse> getShipmentByOrderId(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long orderId) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "COURIER", "ADMIN");
        return ResponseEntity.ok(shipmentService.getShipmentByOrderId(orderId));
    }

    @GetMapping("/tracking/{trackingNumber}")
    public ResponseEntity<ShipmentResponse> getShipmentByTrackingNumber(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable String trackingNumber) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "COURIER", "ADMIN");
        return ResponseEntity.ok(shipmentService.getShipmentByTrackingNumber(trackingNumber));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ShipmentResponse>> getShipmentsByStatus(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable ShipmentStatus status) {
        authorizationService.checkRole(role, userId, "COURIER", "ADMIN");
        return ResponseEntity.ok(shipmentService.getShipmentsByStatus(status));
    }

    @PutMapping("/{shipmentId}/delivered")
    public ResponseEntity<ShipmentResponse> markDelivered(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long shipmentId) {
        authorizationService.checkRole(role, userId, "COURIER", "ADMIN");
        ShipmentResponse response = shipmentService.markDelivered(shipmentId);
        auditLogger.log("SHIPMENT_DELIVERED", "Kargo teslim edildi: " + response.getTrackingNumber(), userId, role);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{shipmentId}/returned")
    public ResponseEntity<ShipmentResponse> markReturned(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long shipmentId) {
        authorizationService.checkRole(role, userId, "COURIER", "ADMIN");
        ShipmentResponse response = shipmentService.markReturned(shipmentId);
        auditLogger.log("SHIPMENT_RETURNED", "Kargo iade edildi: " + response.getTrackingNumber(), userId, role);
        return ResponseEntity.ok(response);
    }
}
