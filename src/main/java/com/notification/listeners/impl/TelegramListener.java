package com.notification.listeners.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification.listeners.Listener;
import com.notification.model.MessageDTO;
import com.notification.model.entity.TelegramInbox;
import com.notification.repository.TelegramRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.support.converter.StringJsonMessageConverter;

import java.util.List;

public class TelegramListener implements Listener {

    private final TelegramRepository telegramRepository;


    public TelegramListener(TelegramRepository telegramRepository) {
        this.telegramRepository = telegramRepository;
    }

    @Override
    public void listen(MessageDTO message) {
        List<TelegramInbox> allByKeyAndValue = telegramRepository.findAllByKeyAndValue(message.getKey(), message.getValue());
        if (!allByKeyAndValue.isEmpty()) {
            TelegramInbox telegramInbox = new TelegramInbox(
                    message.getTopic(),
                    message.getKey(),
                    message.getValue()
            );
            telegramRepository.save(telegramInbox);
        } else {
            System.out.println("not found");
        }
    }
}
