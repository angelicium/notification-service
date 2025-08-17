package com.notification.repository;

import com.notification.model.entity.TelegramInbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TelegramRepository extends JpaRepository<TelegramInbox, UUID> {
    public List<TelegramInbox> findAllByKeyAndValue(String key, String value);
}
