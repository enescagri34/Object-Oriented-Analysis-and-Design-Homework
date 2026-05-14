package com.smartlogistics.domain.notification;

public interface NotificationObserver {
    void notify(String title, String message);
}
