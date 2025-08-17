package com.notification.repository;

import com.notification.model.entity.EmailInbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EmailRepository extends JpaRepository<EmailInbox, UUID> {
    public List<EmailInbox> findAllByKeyAndValue(String key, String value);
}
