package com.notification.listeners.impl;

import com.notification.listeners.Listener;
import com.notification.model.MessageDTO;
import com.notification.model.entity.EmailInbox;
import com.notification.repository.EmailRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class EmailListener implements Listener {

private final EmailRepository emailRepository;

    public EmailListener(EmailRepository emailRepository) {
        this.emailRepository = emailRepository;
    }

    @Override
    @KafkaListener(topics = "email-events", groupId = "notification-group")
    public void listen(MessageDTO message) {
        List<EmailInbox> allByKeyAndValue = emailRepository.findAllByKeyAndValue(message.getKey(), message.getValue());

        if (allByKeyAndValue.isEmpty()) {
            EmailInbox emailInbox = new EmailInbox(
                    message.getTopic(),
                    message.getKey(),
                    message.getValue()
            );
            emailRepository.save(emailInbox);
        } else {
            log.info("EmailInbox already exists");
        }
    }
}
