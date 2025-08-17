package com.notification.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class MessageDTO {

    private String topic;

    private String key;

    private String value;
}
