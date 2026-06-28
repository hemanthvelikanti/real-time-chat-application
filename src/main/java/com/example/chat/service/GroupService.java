package com.example.chat.service;

import com.example.chat.dto.CreateGroupRequest;
import com.example.chat.dto.GroupMemberRequest;
import com.example.chat.dto.GroupResponse;
import com.example.chat.exception.ResourceNotFoundException;
import com.example.chat.model.AppUser;
import com.example.chat.model.ChatGroup;
import com.example.chat.repository.GroupRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GroupService {

    private final GroupRepository groupRepository;
    private final UserService userService;
    private final ChatMapper mapper;

    public GroupService(GroupRepository groupRepository, UserService userService, ChatMapper mapper) {
        this.groupRepository = groupRepository;
        this.userService = userService;
        this.mapper = mapper;
    }

    @Transactional
    public GroupResponse create(CreateGroupRequest request) {
        AppUser current = userService.currentUser();
        ChatGroup group = new ChatGroup();
        group.setName(request.name());
        group.setCreatedBy(current);
        group.getMembers().add(current);
        return mapper.toGroupResponse(groupRepository.save(group));
    }

    @Transactional
    public GroupResponse addMember(Long groupId, GroupMemberRequest request) {
        ChatGroup group = findGroup(groupId);
        group.getMembers().add(userService.findEntity(request.userId()));
        return mapper.toGroupResponse(group);
    }

    @Transactional
    public GroupResponse removeMember(Long groupId, Long userId) {
        ChatGroup group = findGroup(groupId);
        group.getMembers().removeIf(member -> member.getId().equals(userId));
        return mapper.toGroupResponse(group);
    }

    private ChatGroup findGroup(Long groupId) {
        return groupRepository.findWithMembersById(groupId)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + groupId));
    }
}
