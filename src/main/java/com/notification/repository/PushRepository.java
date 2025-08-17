package com.notification.repository;

import com.notification.model.entity.PushInbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PushRepository extends JpaRepository<PushInbox, UUID> {
    public List<PushInbox> findAllByKeyAndValue(String key, String value);
}
