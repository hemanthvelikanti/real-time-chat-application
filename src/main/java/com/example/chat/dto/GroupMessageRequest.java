package com.example.chat.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record GroupMessageRequest(
        @NotNull Long groupId,
        @NotBlank String content
) {
}
