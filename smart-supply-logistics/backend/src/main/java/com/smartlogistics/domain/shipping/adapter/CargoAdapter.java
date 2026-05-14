package com.smartlogistics.domain.shipping.adapter;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.shipping.CargoCompanyType;

import java.math.BigDecimal;

/**
 * TASARIM DESENİ: Adapter
 * 
 * Amaç: Birbirinden farklı arayüzlere (API) sahip olan kargo firmalarının 
 * (Aras, Yurtiçi vb.) sistemle uyumlu çalışmasını sağlamak için ortak bir 
 * arayüz sunmaktır. Bu desen, dış servislerin iç sisteme olan bağımlılığını 
 * minimize eder ve "uyumsuz" yapıları konuşturur.
 */
public interface CargoAdapter {
    CargoCompanyType getSupportedCompany();
    String generateTrackingNumber(Order order);
    BigDecimal calculateBasePrice(double weightKg, double distanceKm);
}
