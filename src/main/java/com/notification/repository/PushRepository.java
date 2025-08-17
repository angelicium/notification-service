package com.notification.repository;

import com.notification.model.entity.PushInbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PushRepository extends JpaRepository<PushInbox, UUID> {
    @Query(value = "SELECT * FROM push_inbox WHERE key = :key AND value = :value",  nativeQuery = true)
    public List<PushInbox> findAllByKeyAndValue(@Param("key") String key, @Param("value") String value);

}
