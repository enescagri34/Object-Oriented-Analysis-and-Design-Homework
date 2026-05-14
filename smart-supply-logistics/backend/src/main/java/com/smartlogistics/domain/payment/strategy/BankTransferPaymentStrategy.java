package com.smartlogistics.domain.payment.strategy;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.payment.PaymentMethodType;
import com.smartlogistics.domain.payment.PaymentResult;
import com.smartlogistics.dto.request.PaymentRequest;
import org.springframework.stereotype.Component;

@Component
public class BankTransferPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentMethodType getSupportedType() {
        return PaymentMethodType.BANK_TRANSFER;
    }

    @Override
    public PaymentResult pay(Order order, PaymentRequest request) {
        // Simulating bank transfer payment
        String transactionReference = "BT-" + System.currentTimeMillis();
        return PaymentResult.success(transactionReference, "Havale ödemesi başarıyla alındı.");
    }
}
