package com.notification.model.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@Table(name = "email_inbox")
public class EmailInbox {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private LocalDateTime created_at;

    @Column
    private String topic;

    @Column
    private String key;

    @Column
    private String value;

    @Column
    private boolean processed;

    @Column
    private int attempt;

    public EmailInbox(String topic, String key, String value) {
        this.topic = topic;
        this.key = key;
        this.value = value;
        processed = false;
        attempt = 0;
    }

    public EmailInbox() {

    }
}

