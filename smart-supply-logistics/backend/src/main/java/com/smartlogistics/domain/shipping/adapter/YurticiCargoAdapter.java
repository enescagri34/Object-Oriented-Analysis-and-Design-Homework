package com.smartlogistics.domain.shipping.adapter;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.shipping.CargoCompanyType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class YurticiCargoAdapter implements CargoAdapter {

    @Override
    public CargoCompanyType getSupportedCompany() {
        return CargoCompanyType.YURTICI;
    }

    @Override
    public String generateTrackingNumber(Order order) {
        return "YRT-" + order.getOrderNumber() + "-" + System.currentTimeMillis();
    }

    @Override
    public BigDecimal calculateBasePrice(double weightKg, double distanceKm) {
        double price = weightKg * 9 + distanceKm * 0.60;
        return BigDecimal.valueOf(price);
    }
}
