package com.example.chat.repository;

import com.example.chat.model.ChatGroup;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GroupRepository extends JpaRepository<ChatGroup, Long> {

    @EntityGraph(attributePaths = {"members", "createdBy"})
    Optional<ChatGroup> findWithMembersById(Long id);
}
