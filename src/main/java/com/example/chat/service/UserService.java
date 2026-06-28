package com.example.chat.service;

import com.example.chat.dto.UserResponse;
import com.example.chat.exception.ResourceNotFoundException;
import com.example.chat.model.AppUser;
import com.example.chat.model.PresenceStatus;
import com.example.chat.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ChatMapper mapper;

    public UserService(UserRepository userRepository, ChatMapper mapper) {
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> listUsers() {
        return userRepository.findAll().stream().map(mapper::toUserResponse).toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findUser(Long id) {
        return mapper.toUserResponse(findEntity(id));
    }

    @Transactional(readOnly = true)
    public List<UserResponse> onlineUsers() {
        return userRepository.findByPresenceStatus(PresenceStatus.ONLINE).stream().map(mapper::toUserResponse).toList();
    }

    @Transactional(readOnly = true)
    public AppUser currentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Current user not found"));
    }

    @Transactional(readOnly = true)
    public AppUser findEntity(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    @Transactional(readOnly = true)
    public AppUser findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
    }

    @Transactional
    public void setPresence(String username, PresenceStatus status) {
        userRepository.findByUsername(username).ifPresent(user -> user.setPresenceStatus(status));
    }
}
