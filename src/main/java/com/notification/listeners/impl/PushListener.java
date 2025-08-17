package com.notification.listeners.impl;

import com.notification.listeners.Listener;
import com.notification.model.MessageDTO;
import com.notification.model.entity.PushInbox;
import com.notification.repository.PushRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class PushListener implements Listener {

    private final PushRepository pushRepository;

    public PushListener(PushRepository pushRepository) {
        this.pushRepository = pushRepository;
    }

    @Override
    @KafkaListener(topics = "push-events", groupId = "notification-group")
    public void listen(MessageDTO message) {
        List<PushInbox> allByKeyAndValue = pushRepository.findAllByKeyAndValue(message.getKey(), message.getValue());

        if (allByKeyAndValue.isEmpty()) {
            PushInbox pushInbox = new PushInbox(
                    message.getTopic(),
                    message.getKey(),
                    message.getValue()
            );
            pushRepository.save(pushInbox);
        } else {
            log.info("PushInbox already exists");
        }
    }
}
