package com.notification.listeners;

import com.notification.model.MessageDTO;

public interface Listener {

    void listen(MessageDTO message);
}
