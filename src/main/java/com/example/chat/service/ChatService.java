package com.example.chat.service;

import com.example.chat.dto.GroupMessageRequest;
import com.example.chat.dto.MessageResponse;
import com.example.chat.dto.SendMessageRequest;
import com.example.chat.exception.ChatConflictException;
import com.example.chat.model.AppUser;
import com.example.chat.model.ChatGroup;
import com.example.chat.model.ChatMessage;
import com.example.chat.model.MessageStatus;
import com.example.chat.repository.GroupRepository;
import com.example.chat.repository.MessageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChatService {

    private final MessageRepository messageRepository;
    private final UserService userService;
    private final GroupRepository groupRepository;
    private final ChatMapper mapper;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatService(
            MessageRepository messageRepository,
            UserService userService,
            GroupRepository groupRepository,
            ChatMapper mapper,
            SimpMessagingTemplate messagingTemplate
    ) {
        this.messageRepository = messageRepository;
        this.userService = userService;
        this.groupRepository = groupRepository;
        this.mapper = mapper;
        this.messagingTemplate = messagingTemplate;
    }

    @Transactional
    public MessageResponse sendPrivate(SendMessageRequest request) {
        return sendPrivate(request, userService.currentUser());
    }

    @Transactional
    public MessageResponse sendPrivate(SendMessageRequest request, String senderUsername) {
        return sendPrivate(request, userService.findByUsername(senderUsername));
    }

    private MessageResponse sendPrivate(SendMessageRequest request, AppUser sender) {
        AppUser receiver = userService.findEntity(request.receiverId());
        ChatMessage message = new ChatMessage();
        message.setSender(sender);
        message.setReceiver(receiver);
        message.setContent(request.content());
        message.setStatus(MessageStatus.SENT);
        MessageResponse response = mapper.toMessageResponse(messageRepository.save(message));
        messagingTemplate.convertAndSendToUser(receiver.getUsername(), "/queue/messages", response);
        return response;
    }

    @Transactional
    public MessageResponse sendGroup(GroupMessageRequest request) {
        return sendGroup(request, userService.currentUser());
    }

    @Transactional
    public MessageResponse sendGroup(GroupMessageRequest request, String senderUsername) {
        return sendGroup(request, userService.findByUsername(senderUsername));
    }

    private MessageResponse sendGroup(GroupMessageRequest request, AppUser sender) {
        ChatGroup group = groupRepository.findWithMembersById(request.groupId())
                .orElseThrow(() -> new com.example.chat.exception.ResourceNotFoundException("Group not found: " + request.groupId()));
        if (group.getMembers().stream().noneMatch(member -> member.getId().equals(sender.getId()))) {
            throw new ChatConflictException("Sender is not a group member");
        }
        ChatMessage message = new ChatMessage();
        message.setSender(sender);
        message.setGroup(group);
        message.setContent(request.content());
        message.setStatus(MessageStatus.SENT);
        MessageResponse response = mapper.toMessageResponse(messageRepository.save(message));
        messagingTemplate.convertAndSend("/topic/groups/" + group.getId(), response);
        return response;
    }

    @Transactional(readOnly = true)
    public Page<MessageResponse> privateHistory(Long otherUserId, int page, int size) {
        AppUser current = userService.currentUser();
        return messageRepository.privateHistory(current.getId(), otherUserId, PageRequest.of(page, size))
                .map(mapper::toMessageResponse);
    }

    @Transactional(readOnly = true)
    public Page<MessageResponse> groupMessages(Long groupId, int page, int size) {
        return messageRepository.findByGroupIdOrderByCreatedTimestampDesc(groupId, PageRequest.of(page, size))
                .map(mapper::toMessageResponse);
    }
}
