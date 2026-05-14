package com.smartlogistics.controller;

import com.smartlogistics.dto.request.CreateOrderAndPayRequest;
import com.smartlogistics.dto.response.OrderProcessResponse;
import com.smartlogistics.facade.OrderProcessFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.smartlogistics.security.AuthorizationService;
import com.smartlogistics.infrastructure.logging.AuditLogger;

@RestController
@RequestMapping("/api/order-process")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderProcessController {

    private final OrderProcessFacade orderProcessFacade;
    private final AuthorizationService authorizationService;
    private final AuditLogger auditLogger;

    @PostMapping("/create-and-pay")
    public ResponseEntity<OrderProcessResponse> createOrderAndPay(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @Valid @RequestBody CreateOrderAndPayRequest request) {
        authorizationService.checkRole(role, userId, "CUSTOMER", "ADMIN");
        OrderProcessResponse response = orderProcessFacade.createOrderAndPay(request);
        auditLogger.log("ORDER_PROCESS_COMPLETED", "Hızlı sipariş oluşturuldu: " + response.getOrder().getOrderNumber(), userId, role);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
