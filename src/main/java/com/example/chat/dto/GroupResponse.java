package com.example.chat.dto;

import java.time.LocalDateTime;
import java.util.Set;

public record GroupResponse(
        Long id,
        String name,
        Long createdBy,
        LocalDateTime createdAt,
        Set<Long> memberIds
) {
}
