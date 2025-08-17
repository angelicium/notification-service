package com.notification.scheduler.impl;

import com.notification.model.entity.EmailInbox;
import com.notification.repository.EmailRepository;
import com.notification.scheduler.NotificationScheduler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class EmailScheduler implements NotificationScheduler {

    @Autowired
    private EmailRepository emailRepository;

    @Override
    @Scheduled(fixedRate = 1000)
    public void process() {
        List<EmailInbox> emailInboxList = emailRepository.findTop50ByProcessedFalseOrderByCreatedAtAsc();
        emailInboxList.forEach(emailInbox ->
        {log.info("Обработано событие: Key: "+emailInbox.getKey()+", Payload: <body>, topic: "+emailInbox.getTopic()+"");
        });

    }
}
