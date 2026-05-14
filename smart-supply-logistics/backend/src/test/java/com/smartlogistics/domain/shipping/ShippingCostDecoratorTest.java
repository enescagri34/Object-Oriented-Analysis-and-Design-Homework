package com.smartlogistics.domain.shipping;

import com.smartlogistics.domain.shipping.decorator.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ShippingCostDecoratorTest {

    @Test
    void baseShippingCost_shouldReturnBasePrice() {
        ShippingCost cost = new BaseShippingCost(new BigDecimal("85.00"));
        assertEquals(new BigDecimal("85.00"), cost.calculate());
    }

    @Test
    void insuredShippingDecorator_shouldAddInsuranceFee() {
        ShippingCost cost = new BaseShippingCost(new BigDecimal("85.00"));
        cost = new InsuredShippingDecorator(cost);
        assertEquals(new BigDecimal("110.00"), cost.calculate()); // 85 + 25
    }

    @Test
    void fragileItemDecorator_shouldAddFragileProtectionFee() {
        ShippingCost cost = new BaseShippingCost(new BigDecimal("85.00"));
        cost = new FragileItemDecorator(cost);
        assertEquals(new BigDecimal("100.00"), cost.calculate()); // 85 + 15
    }

    @Test
    void combinedDecorators_shouldAddAllExtraFees() {
        ShippingCost cost = new BaseShippingCost(new BigDecimal("85.00"));
        cost = new InsuredShippingDecorator(cost);
        cost = new FragileItemDecorator(cost);
        assertEquals(new BigDecimal("125.00"), cost.calculate()); // 85 + 25 + 15
    }
}
