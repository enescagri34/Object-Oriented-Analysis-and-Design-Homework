package com.smartlogistics.domain.shipping.decorator;

import java.math.BigDecimal;

/**
 * TASARIM DESENİ: Decorator
 * 
 * Amaç: Temel kargo maliyetine (BaseShippingCost) çalışma zamanında (Runtime) 
 * dinamik olarak yeni özellikler (Sigorta, Hassas Paket vb.) eklemeyi sağlar. 
 * Kalıtım yerine kompozisyon kullanarak sınıf patlamasını (Class Explosion) 
 * önler ve nesnelere esnek sorumluluklar yükler.
 */
public abstract class ShippingCostDecorator implements ShippingCost {

    protected final ShippingCost wrappedCost;

    public ShippingCostDecorator(ShippingCost wrappedCost) {
        this.wrappedCost = wrappedCost;
    }
}
