package com.smartlogistics.domain.payment.strategy;

import com.smartlogistics.domain.order.Order;
import com.smartlogistics.domain.payment.PaymentMethodType;
import com.smartlogistics.domain.payment.PaymentResult;
import com.smartlogistics.dto.request.PaymentRequest;

/**
 * TASARIM DESENİ: Strategy
 * 
 * Amaç: Farklı ödeme işleme algoritmalarını (Kredi Kartı, Havale, Kripto) 
 * ortak bir arayüz arkasında kapsülleyerek, çalışma zamanında (Runtime) 
 * birbirlerinin yerine kullanılabilmelerini sağlamaktır. 
 * Sisteme yeni ödeme yöntemleri eklenmesini kolaylaştırır.
 */
public interface PaymentStrategy {
    PaymentMethodType getSupportedType();
    PaymentResult pay(Order order, PaymentRequest request);
}
