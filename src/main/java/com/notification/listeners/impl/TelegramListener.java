package com.notification.listeners.impl;

import com.notification.listeners.Listener;
import com.notification.model.MessageDTO;
import com.notification.model.entity.TelegramInbox;
import com.notification.repository.TelegramRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class TelegramListener implements Listener {

    private final TelegramRepository telegramRepository;

    public TelegramListener(TelegramRepository telegramRepository) {
        this.telegramRepository = telegramRepository;
    }

    @Override
    public void listen(MessageDTO message) {
        List<TelegramInbox> allByKeyAndValue = telegramRepository.findAllByKeyAndValue(message.getKey(), message.getValue());
        if (allByKeyAndValue.isEmpty()) {
            TelegramInbox telegramInbox = new TelegramInbox(
                    message.getTopic(),
                    message.getKey(),
                    message.getValue()
            );
            telegramRepository.save(telegramInbox);
        } else {
            log.info("TelegramInbox already exists");
        }
    }
}
