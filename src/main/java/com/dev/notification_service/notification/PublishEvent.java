package com.dev.notification_service.notification;

public record PublishEvent(Long userId, NotificationResponse response) {
}
