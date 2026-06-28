package com.example.chat.service;

import com.example.chat.model.PresenceStatus;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.security.Principal;

@Component
public class PresenceEventListener {

    private final UserService userService;

    public PresenceEventListener(UserService userService) {
        this.userService = userService;
    }

    @EventListener
    public void onConnected(SessionConnectedEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        Principal principal = accessor.getUser();
        if (principal != null) {
            userService.setPresence(principal.getName(), PresenceStatus.ONLINE);
        }
    }

    @EventListener
    public void onDisconnected(SessionDisconnectEvent event) {
        Principal principal = event.getUser();
        if (principal != null) {
            userService.setPresence(principal.getName(), PresenceStatus.OFFLINE);
        }
    }
}
