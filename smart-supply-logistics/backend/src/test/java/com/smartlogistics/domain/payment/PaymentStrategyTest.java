package com.smartlogistics.domain.payment;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.payment.strategy.*;
import com.smartlogistics.dto.request.PaymentRequest;
import com.smartlogistics.exception.BusinessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PaymentStrategyTest {

    private PaymentStrategyProvider provider;
    private CreditCardPaymentStrategy creditCardStrategy;
    private BankTransferPaymentStrategy bankTransferStrategy;
    private CryptoPaymentStrategy cryptoStrategy;
    private Order order;

    @BeforeEach
    void setUp() {
        creditCardStrategy = new CreditCardPaymentStrategy();
        bankTransferStrategy = new BankTransferPaymentStrategy();
        cryptoStrategy = new CryptoPaymentStrategy();
        provider = new PaymentStrategyProvider(Arrays.asList(creditCardStrategy, bankTransferStrategy, cryptoStrategy));
        order = Order.builder().orderNumber("ORD-001").totalAmount(BigDecimal.valueOf(100)).build();
    }

    @Test
    void creditCardPayment_shouldReturnSuccessfulResult() {
        PaymentRequest request = PaymentRequest.builder()
                .orderId(1L)
                .methodType(PaymentMethodType.CREDIT_CARD)
                .build();

        PaymentResult result = creditCardStrategy.pay(order, request);

        assertTrue(result.isSuccess());
        assertTrue(result.getTransactionReference().startsWith("CC-"));
    }

    @Test
    void bankTransferPayment_shouldReturnSuccessfulResult() {
        PaymentRequest request = PaymentRequest.builder()
                .orderId(1L)
                .methodType(PaymentMethodType.BANK_TRANSFER)
                .build();

        PaymentResult result = bankTransferStrategy.pay(order, request);

        assertTrue(result.isSuccess());
        assertTrue(result.getTransactionReference().startsWith("BT-"));
    }

    @Test
    void cryptoPayment_shouldReturnSuccessfulResult() {
        PaymentRequest request = PaymentRequest.builder()
                .orderId(1L)
                .methodType(PaymentMethodType.CRYPTO)
                .build();

        PaymentResult result = cryptoStrategy.pay(order, request);

        assertTrue(result.isSuccess());
        assertTrue(result.getTransactionReference().startsWith("CRYPTO-"));
    }

    @Test
    void provider_shouldReturnCorrectStrategyForCreditCard() {
        PaymentStrategy strategy = provider.getStrategy(PaymentMethodType.CREDIT_CARD);
        assertEquals(PaymentMethodType.CREDIT_CARD, strategy.getSupportedType());
    }

    @Test
    void provider_withNullType_shouldThrowBusinessException() {
        assertThrows(BusinessException.class, () -> provider.getStrategy(null));
    }
}
