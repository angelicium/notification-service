package com.notification.repository;

import com.notification.model.entity.SmsInbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SmsRepository extends JpaRepository<SmsInbox, UUID> {
    @Query(value = "SELECT * FROM sms_inbox WHERE key = :key AND value = :value",  nativeQuery = true)
    public List<SmsInbox> findAllByKeyAndValue(@Param("key") String key,@Param("value") String value);
}
