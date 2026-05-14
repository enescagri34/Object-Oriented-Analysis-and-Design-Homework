package com.smartlogistics.domain.shipping;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.shipping.adapter.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CargoAdapterTest {

    private Order order;
    private ArasCargoAdapter arasAdapter;
    private YurticiCargoAdapter yurticiAdapter;
    private GlobalExpressCargoAdapter globalExpressAdapter;

    @BeforeEach
    void setUp() {
        order = Order.builder()
                .orderNumber("ORD-001")
                .build();
        arasAdapter = new ArasCargoAdapter();
        yurticiAdapter = new YurticiCargoAdapter();
        globalExpressAdapter = new GlobalExpressCargoAdapter();
    }

    @Test
    void arasAdapter_shouldGenerateArasTrackingNumber() {
        String tracking = arasAdapter.generateTrackingNumber(order);
        assertTrue(tracking.startsWith("ARAS-ORD-001-"));
    }

    @Test
    void yurticiAdapter_shouldGenerateYurticiTrackingNumber() {
        String tracking = yurticiAdapter.generateTrackingNumber(order);
        assertTrue(tracking.startsWith("YRT-ORD-001-"));
    }

    @Test
    void globalExpressAdapter_shouldGenerateGlobalTrackingNumber() {
        String tracking = globalExpressAdapter.generateTrackingNumber(order);
        assertTrue(tracking.startsWith("GLB-ORD-001-"));
    }

    @Test
    void arasAdapter_shouldCalculateBasePriceCorrectly() {
        // weightKg = 2.5, distanceKm = 120
        // Aras: 2.5 * 10 + 120 * 0.5 = 25 + 60 = 85
        BigDecimal price = arasAdapter.calculateBasePrice(2.5, 120);
        assertEquals(BigDecimal.valueOf(85.0), price);
    }
}
