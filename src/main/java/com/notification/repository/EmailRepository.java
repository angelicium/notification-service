package com.notification.repository;

import com.notification.model.entity.EmailInbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EmailRepository extends JpaRepository<EmailInbox, UUID> {
    @Query(value = "SELECT * FROM email_inbox WHERE key = :key AND value = :value",   nativeQuery = true)
    public List<EmailInbox> findAllByKeyAndValue(@Param("key") String key,@Param("value") String value);

    public List<EmailInbox> findTop50ByProcessedFalseOrderByCreatedAtAsc();
}
