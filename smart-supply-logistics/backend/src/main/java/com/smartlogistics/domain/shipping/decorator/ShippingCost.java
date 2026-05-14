package com.smartlogistics.domain.shipping.decorator;

import java.math.BigDecimal;

/**
 * TASARIM DESENİ: Decorator (Bileşen Arayüzü)
 * 
 * Amaç: Temel ve eklenmiş kargo maliyeti hesaplama davranışları için 
 * ortak bir sözleşme sunmaktır.
 */
public interface ShippingCost {
    BigDecimal calculate();
}
