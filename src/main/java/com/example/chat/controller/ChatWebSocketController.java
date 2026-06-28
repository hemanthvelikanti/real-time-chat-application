package com.example.chat.controller;

import com.example.chat.dto.GroupMessageRequest;
import com.example.chat.dto.MessageResponse;
import com.example.chat.dto.SendMessageRequest;
import com.example.chat.service.ChatService;
import jakarta.validation.Valid;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
public class ChatWebSocketController {

    private final ChatService chatService;

    public ChatWebSocketController(ChatService chatService) {
        this.chatService = chatService;
    }

    @MessageMapping("/chat/private")
    public MessageResponse privateMessage(@Valid @Payload SendMessageRequest request, Principal principal) {
        return chatService.sendPrivate(request, principal.getName());
    }

    @MessageMapping("/chat/group")
    public MessageResponse groupMessage(@Valid @Payload GroupMessageRequest request, Principal principal) {
        return chatService.sendGroup(request, principal.getName());
    }
}
