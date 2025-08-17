package com.notification.repository;

import com.notification.model.entity.TelegramInbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TelegramRepository extends JpaRepository<TelegramInbox, UUID> {
    @Query(value = "SELECT * FROM telegram_inbox WHERE key = :key AND value = :value", nativeQuery = true)
    public List<TelegramInbox> findAllByKeyAndValue(@Param("key") String key,@Param("value") String value);
}
