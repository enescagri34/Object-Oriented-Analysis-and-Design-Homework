package com.smartlogistics.domain.payment.strategy;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.payment.PaymentMethodType;
import com.smartlogistics.domain.payment.PaymentResult;
import com.smartlogistics.dto.request.PaymentRequest;
import org.springframework.stereotype.Component;

@Component
public class CreditCardPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentMethodType getSupportedType() {
        return PaymentMethodType.CREDIT_CARD;
    }

    @Override
    public PaymentResult pay(Order order, PaymentRequest request) {
        // Simulating credit card payment
        String transactionReference = "CC-" + System.currentTimeMillis();
        return PaymentResult.success(transactionReference, "Kredi kartı ödemesi başarıyla alındı.");
    }
}
