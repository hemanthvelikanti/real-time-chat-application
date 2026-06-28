package com.example.chat.service;

import com.example.chat.dto.GroupResponse;
import com.example.chat.dto.MessageResponse;
import com.example.chat.dto.UserResponse;
import com.example.chat.model.AppUser;
import com.example.chat.model.ChatGroup;
import com.example.chat.model.ChatMessage;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ChatMapper {

    public UserResponse toUserResponse(AppUser user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getPresenceStatus());
    }

    public MessageResponse toMessageResponse(ChatMessage message) {
        return new MessageResponse(
                message.getId(),
                message.getSender().getId(),
                message.getReceiver() == null ? null : message.getReceiver().getId(),
                message.getGroup() == null ? null : message.getGroup().getId(),
                message.getContent(),
                message.getCreatedTimestamp(),
                message.getStatus()
        );
    }

    public GroupResponse toGroupResponse(ChatGroup group) {
        return new GroupResponse(
                group.getId(),
                group.getName(),
                group.getCreatedBy().getId(),
                group.getCreatedAt(),
                group.getMembers().stream().map(AppUser::getId).collect(Collectors.toSet())
        );
    }
}
