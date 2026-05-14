package com.smartlogistics.domain.notification;

import com.smartlogistics.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SystemNotificationObserver implements NotificationObserver {

    private final NotificationService notificationService;

    @Override
    public void notify(String title, String message) {
        log.info("Sistem içi bildirim oluşturuluyor: [{}]", title);
        notificationService.createNotification(title, message, NotificationType.STOCK_ALERT);
    }
}
