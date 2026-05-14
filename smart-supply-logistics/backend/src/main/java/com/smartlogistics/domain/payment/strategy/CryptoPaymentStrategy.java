package com.smartlogistics.domain.payment.strategy;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.payment.PaymentMethodType;
import com.smartlogistics.domain.payment.PaymentResult;
import com.smartlogistics.dto.request.PaymentRequest;
import org.springframework.stereotype.Component;

@Component
public class CryptoPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentMethodType getSupportedType() {
        return PaymentMethodType.CRYPTO;
    }

    @Override
    public PaymentResult pay(Order order, PaymentRequest request) {
        // Simulating crypto payment
        String transactionReference = "CRYPTO-" + System.currentTimeMillis();
        return PaymentResult.success(transactionReference, "Kripto ödemesi başarıyla alındı.");
    }
}
