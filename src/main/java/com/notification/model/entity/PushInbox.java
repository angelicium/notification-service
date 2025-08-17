package com.notification.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "push_inbox")
@Data
public class PushInbox {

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

    public PushInbox(String topic, String key, String value) {
        this.topic = topic;
        this.key = key;
        this.value = value;
        processed = false;
        attempt = 0;
    }

    public PushInbox() {

    }
}
