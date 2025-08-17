package com.notification.listeners.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification.listeners.Listener;
import com.notification.model.MessageDTO;
import com.notification.model.entity.SmsInbox;
import com.notification.repository.SmsRepository;

import java.util.List;

public class SmsListener implements Listener {

    private final SmsRepository smsRepository;

    public SmsListener(SmsRepository smsRepository) {
        this.smsRepository = smsRepository;
    }

    @Override
    public void listen(MessageDTO message) {
        List<SmsInbox> allByKeyAndValue = smsRepository.findAllByKeyAndValue(message.getKey(), message.getValue());
        if (!allByKeyAndValue.isEmpty()) {
            SmsInbox smsInbox = new SmsInbox(
                    message.getTopic(),
                    message.getKey(),
                    message.getValue()
            );
            smsRepository.save(smsInbox);
        }else System.out.println("No sms found");
    }
}
