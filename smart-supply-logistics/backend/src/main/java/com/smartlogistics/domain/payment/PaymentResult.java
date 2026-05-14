package com.smartlogistics.domain.payment;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResult {
    private boolean success;
    private String transactionReference;
    private String message;

    public static PaymentResult success(String reference, String message) {
        return PaymentResult.builder()
                .success(true)
                .transactionReference(reference)
                .message(message)
                .build();
    }

    public static PaymentResult failed(String message) {
        return PaymentResult.builder()
                .success(false)
                .message(message)
                .build();
    }
}
