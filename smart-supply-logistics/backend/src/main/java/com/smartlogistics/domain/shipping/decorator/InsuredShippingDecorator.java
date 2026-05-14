package com.smartlogistics.domain.shipping.decorator;

import java.math.BigDecimal;

public class InsuredShippingDecorator extends ShippingCostDecorator {

    public InsuredShippingDecorator(ShippingCost wrappedCost) {
        super(wrappedCost);
    }

    @Override
    public BigDecimal calculate() {
        return wrappedCost.calculate().add(new BigDecimal("25.00"));
    }
}
