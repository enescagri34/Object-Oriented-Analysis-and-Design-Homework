package com.smartlogistics.domain.shipping.adapter;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.shipping.CargoCompanyType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ArasCargoAdapter implements CargoAdapter {

    @Override
    public CargoCompanyType getSupportedCompany() {
        return CargoCompanyType.ARAS;
    }

    @Override
    public String generateTrackingNumber(Order order) {
        return "ARAS-" + order.getOrderNumber() + "-" + System.currentTimeMillis();
    }

    @Override
    public BigDecimal calculateBasePrice(double weightKg, double distanceKm) {
        double price = weightKg * 10 + distanceKm * 0.50;
        return BigDecimal.valueOf(price);
    }
}
