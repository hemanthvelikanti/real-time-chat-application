package com.example.chat.dto;

import com.example.chat.model.PresenceStatus;

public record UserResponse(
        Long id,
        String username,
        String email,
        PresenceStatus presenceStatus
) {
}
