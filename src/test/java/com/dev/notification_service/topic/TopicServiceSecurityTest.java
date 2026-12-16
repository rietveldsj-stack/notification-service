package com.dev.notification_service.topic;

import com.dev.notification_service.config.MethodSecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest(classes = {TopicService.class, MethodSecurityConfig.class})
public class TopicServiceSecurityTest {

    @Autowired
    private TopicService topicService;

    @MockitoBean
    private TopicRepository topicRepository;

    @Test
    @WithMockUser(roles = "USER")
    void createTopic_asUser_isDenied() {
        assertThrows(AccessDeniedException.class, () -> topicService.createTopic("Test"));
    }
}
