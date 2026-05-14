package com.smartlogistics.domain.shipping.decorator;

import java.math.BigDecimal;

public class BaseShippingCost implements ShippingCost {

    private final BigDecimal basePrice;

    public BaseShippingCost(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    @Override
    public BigDecimal calculate() {
        return basePrice;
    }
}
