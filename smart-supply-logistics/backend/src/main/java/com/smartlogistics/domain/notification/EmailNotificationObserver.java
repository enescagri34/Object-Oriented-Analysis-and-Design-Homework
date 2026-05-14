package com.smartlogistics.domain.notification;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailNotificationObserver implements NotificationObserver {

    @Override
    public void notify(String title, String message) {
        // Simüle edilmiş email gönderimi
        log.info("E-posta bildirimi gönderildi: [{}] {}", title, message);
    }
}
