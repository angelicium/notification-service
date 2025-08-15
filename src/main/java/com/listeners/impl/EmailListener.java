package com.listeners.impl;

import com.listeners.Listener;
import com.repository.EmailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmailListener implements Listener {

@Autowired
private final EmailRepository emailRepository;

    @Override
    @KafkaListener(topics = "email-events", groupId = "notification-group")
    public void listen(String message) {


    }
}
