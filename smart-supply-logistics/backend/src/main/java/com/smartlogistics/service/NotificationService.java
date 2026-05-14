package com.smartlogistics.service;

import com.smartlogistics.domain.notification.Notification;
import com.smartlogistics.domain.notification.NotificationType;

import java.util.List;

public interface NotificationService {
    Notification createNotification(String title, String message, NotificationType type);
    List<Notification> getUnreadNotifications();
    void markAsRead(Long id);
}
