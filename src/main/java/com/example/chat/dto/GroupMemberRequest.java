package com.example.chat.dto;

import jakarta.validation.constraints.NotNull;

public record GroupMemberRequest(
        @NotNull Long userId
) {
}
