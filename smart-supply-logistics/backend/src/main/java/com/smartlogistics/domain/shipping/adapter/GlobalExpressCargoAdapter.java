package com.smartlogistics.domain.shipping.adapter;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.shipping.CargoCompanyType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class GlobalExpressCargoAdapter implements CargoAdapter {

    @Override
    public CargoCompanyType getSupportedCompany() {
        return CargoCompanyType.GLOBAL_EXPRESS;
    }

    @Override
    public String generateTrackingNumber(Order order) {
        return "GLB-" + order.getOrderNumber() + "-" + System.currentTimeMillis();
    }

    @Override
    public BigDecimal calculateBasePrice(double weightKg, double distanceKm) {
        double price = weightKg * 15 + distanceKm * 1.20;
        return BigDecimal.valueOf(price);
    }
}
