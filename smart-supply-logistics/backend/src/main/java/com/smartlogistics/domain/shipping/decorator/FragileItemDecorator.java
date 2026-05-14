package com.smartlogistics.domain.shipping.decorator;

import java.math.BigDecimal;

public class FragileItemDecorator extends ShippingCostDecorator {

    public FragileItemDecorator(ShippingCost wrappedCost) {
        super(wrappedCost);
    }

    @Override
    public BigDecimal calculate() {
        return wrappedCost.calculate().add(new BigDecimal("15.00"));
    }
}
