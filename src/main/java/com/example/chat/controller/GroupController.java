package com.example.chat.controller;

import com.example.chat.dto.CreateGroupRequest;
import com.example.chat.dto.GroupMemberRequest;
import com.example.chat.dto.GroupMessageRequest;
import com.example.chat.dto.GroupResponse;
import com.example.chat.dto.MessageResponse;
import com.example.chat.service.ChatService;
import com.example.chat.service.GroupService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupService groupService;
    private final ChatService chatService;

    public GroupController(GroupService groupService, ChatService chatService) {
        this.groupService = groupService;
        this.chatService = chatService;
    }

    @PostMapping
    public GroupResponse create(@Valid @RequestBody CreateGroupRequest request) {
        return groupService.create(request);
    }

    @PostMapping("/{groupId}/members")
    public GroupResponse addMember(@PathVariable Long groupId, @Valid @RequestBody GroupMemberRequest request) {
        return groupService.addMember(groupId, request);
    }

    @DeleteMapping("/{groupId}/members/{userId}")
    public GroupResponse removeMember(@PathVariable Long groupId, @PathVariable Long userId) {
        return groupService.removeMember(groupId, userId);
    }

    @GetMapping("/{groupId}/messages")
    public Page<MessageResponse> messages(
            @PathVariable Long groupId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return chatService.groupMessages(groupId, page, size);
    }

    @PostMapping("/{groupId}/messages")
    public MessageResponse sendGroupMessage(@PathVariable Long groupId, @Valid @RequestBody GroupMessageRequest request) {
        return chatService.sendGroup(new GroupMessageRequest(groupId, request.content()));
    }
}
