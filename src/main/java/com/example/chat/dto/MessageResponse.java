package com.example.chat.dto;

import com.example.chat.model.MessageStatus;

import java.time.LocalDateTime;

public record MessageResponse(
        Long id,
        Long senderId,
        Long receiverId,
        Long groupId,
        String content,
        LocalDateTime createdTimestamp,
        MessageStatus status
) {
}
