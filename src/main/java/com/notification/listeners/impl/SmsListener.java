package com.notification.listeners.impl;

import com.notification.listeners.Listener;
import com.notification.model.MessageDTO;
import com.notification.model.entity.SmsInbox;
import com.notification.repository.SmsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class SmsListener implements Listener {

    private final SmsRepository smsRepository;

    public SmsListener(SmsRepository smsRepository) {
        this.smsRepository = smsRepository;
    }

    @Override
    public void listen(MessageDTO message) {
        List<SmsInbox> allByKeyAndValue = smsRepository.findAllByKeyAndValue(message.getKey(), message.getValue());
        if (allByKeyAndValue.isEmpty()) {
            SmsInbox smsInbox = new SmsInbox(
                    message.getTopic(),
                    message.getKey(),
                    message.getValue()
            );
            smsRepository.save(smsInbox);
        }else{
            log.info("SmsInbox already exists");
        }
    }
}
