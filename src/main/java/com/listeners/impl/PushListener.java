package com.listeners.impl;

import com.listeners.Listener;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PushListener implements Listener {

    @Override
    @KafkaListener(topics = "push-events", groupId = "notification-group")
    public void listen(String message) {

    }
}
