package com.smartlogistics.domain.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * TASARIM DESENİ: Observer
 * 
 * Amaç: Nesneler arasında bire-çok (one-to-many) bir bağımlılık kurarak, 
 * bir nesnenin durumu değiştiğinde (örn: stok azalması) tüm bağımlı 
 * birimlerin (Gözlemciler) otomatik olarak haberdar edilmesini ve 
 * güncellenmesini sağlamaktır.
 */
@Component
@RequiredArgsConstructor
public class StockSubject {

    private final List<NotificationObserver> observers;

    public void attach(NotificationObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void detach(NotificationObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String title, String message) {
        for (NotificationObserver observer : observers) {
            observer.notify(title, message);
        }
    }
}
