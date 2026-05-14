package com.smartlogistics.domain.order.state;

import com.smartlogistics.domain.order.Order;

/**
 * TASARIM DESENİ: State
 * 
 * Amaç: Bir nesnenin iç durumu değiştiğinde davranışının da değişmesini 
 * sağlamaktır. Sipariş süreçlerindeki (Pending, Approved, Shipped vb.) 
 * karmaşık if-else bloklarını her durum için ayrı bir sınıfa bölerek 
 * kodun okunabilirliğini ve yönetilebilirliğini artırır.
 */
public interface OrderState {
    void approve(Order order);
    void startPreparing(Order order);
    void ship(Order order);
    void deliver(Order order);
    void cancel(Order order);
    void returnOrder(Order order);
}
