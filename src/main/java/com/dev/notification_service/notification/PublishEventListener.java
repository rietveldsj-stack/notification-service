package com.dev.notification_service.notification;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class PublishEventListener {

    private final SseService sseService;

    public PublishEventListener(SseService sseService) {
        this.sseService = sseService;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handlePublishEvent(PublishEvent event){

        sseService.sendToUser(event.userId(), event.response());
    }
}
