package com.smartlogistics.domain.payment.strategy;

import com.smartlogistics.domain.payment.PaymentMethodType;
import com.smartlogistics.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class PaymentStrategyProvider {

    private final Map<PaymentMethodType, PaymentStrategy> strategies;

    public PaymentStrategyProvider(List<PaymentStrategy> strategyList) {
        strategies = new EnumMap<>(PaymentMethodType.class);
        for (PaymentStrategy strategy : strategyList) {
            strategies.put(strategy.getSupportedType(), strategy);
        }
    }

    public PaymentStrategy getStrategy(PaymentMethodType type) {
        if (type == null) {
            throw new BusinessException("Ödeme yöntemi boş olamaz.");
        }
        PaymentStrategy strategy = strategies.get(type);
        if (strategy == null) {
            throw new BusinessException("Desteklenmeyen ödeme yöntemi: " + type);
        }
        return strategy;
    }
}
