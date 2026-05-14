package com.smartlogistics.controller;

import com.smartlogistics.dto.request.CreateInitialStockRequest;
import com.smartlogistics.dto.request.StockUpdateRequest;
import com.smartlogistics.dto.response.StockMovementResponse;
import com.smartlogistics.dto.response.StockResponse;
import com.smartlogistics.service.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.smartlogistics.infrastructure.logging.AuditLogger;
import com.smartlogistics.security.AuthorizationService;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class StockController {

    private final StockService stockService;
    private final AuthorizationService authorizationService;
    private final AuditLogger auditLogger;

    @PostMapping("/initial")
    public ResponseEntity<StockResponse> createInitialStock(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @Valid @RequestBody CreateInitialStockRequest request) {
        authorizationService.checkRole(role, userId, "ADMIN");
        StockResponse response = stockService.createInitialStock(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<StockResponse> updateStock(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @Valid @RequestBody StockUpdateRequest request) {
        authorizationService.checkRole(role, userId, "WAREHOUSE_STAFF", "ADMIN", "PROCUREMENT");
        StockResponse response = stockService.updateStock(request);
        auditLogger.log("STOCK_" + request.getMovementType().name(), "Stok güncellendi: " + response.getProductName() + " | Miktar: " + request.getQuantity(), userId, role);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<StockResponse> getStockByProductId(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long productId) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "WAREHOUSE_STAFF", "ADMIN", "PROCUREMENT");
        StockResponse response = stockService.getStockByProductId(productId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{stockId}/movements")
    public ResponseEntity<List<StockMovementResponse>> getStockMovements(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @PathVariable Long stockId) {
        authorizationService.checkRole(role, userId, "WAREHOUSE_STAFF", "ADMIN", "PROCUREMENT");
        List<StockMovementResponse> responses = stockService.getStockMovements(stockId);
        return ResponseEntity.ok(responses);
    }
}
