package com.smartlogistics.dto.response;

import com.smartlogistics.domain.payment.PaymentMethodType;
import com.smartlogistics.domain.payment.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private Long id;
    private Long orderId;
    private String orderNumber;
    private BigDecimal amount;
    private PaymentMethodType methodType;
    private PaymentStatus status;
    private String transactionReference;
    private LocalDateTime createdAt;
}
