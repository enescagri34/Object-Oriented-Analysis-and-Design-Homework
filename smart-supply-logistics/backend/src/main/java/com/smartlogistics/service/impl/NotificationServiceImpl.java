package com.smartlogistics.service.impl;

import com.smartlogistics.domain.notification.Notification;
import com.smartlogistics.domain.notification.NotificationType;
import com.smartlogistics.exception.NotFoundException;
import com.smartlogistics.repository.NotificationRepository;
import com.smartlogistics.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    @Override
    @Transactional
    public Notification createNotification(String title, String message, NotificationType type) {
        Notification notification = Notification.builder()
                .title(title)
                .message(message)
                .type(type)
                .readStatus(false)
                .build();
        return notificationRepository.save(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Notification> getUnreadNotifications() {
        return notificationRepository.findByReadStatusFalse();
    }

    @Override
    @Transactional
    public void markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Bildirim bulunamadı. ID: " + id));
        notification.setReadStatus(true);
        notificationRepository.save(notification);
    }
}
