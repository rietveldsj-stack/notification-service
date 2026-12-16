package com.dev.notification_service.notification;

import com.dev.notification_service.config.MethodSecurityConfig;
import com.dev.notification_service.subscription.SubscriptionRepository;
import com.dev.notification_service.topic.TopicRepository;
import com.dev.notification_service.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest(classes = {NotificationService.class, MethodSecurityConfig.class})
public class NotificationServiceSecurityTest {

    @Autowired
    private NotificationService notificationService;

    @MockitoBean
    private TopicRepository topicRepository;

    @MockitoBean
    private NotificationRepository notificationRepository;

    @MockitoBean
    private SubscriptionRepository subscriptionRepository;

    @MockitoBean
    private UserRepository userRepository;

    @MockitoBean
    private SseService sseService;

    @Test
    @WithMockUser(roles = "USER")
    void publish_asUser_isDenied() {

        assertThrows(AccessDeniedException.class, () -> notificationService.publish(1L, "Hello"));
    }
}
