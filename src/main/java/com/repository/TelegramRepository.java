package com.repository;

import com.entity.TelegramInbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TelegramRepository extends JpaRepository<TelegramInbox, UUID> {
}
