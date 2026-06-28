package com.example.chat.repository;

import com.example.chat.model.ChatMessage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MessageRepository extends JpaRepository<ChatMessage, Long> {

    @EntityGraph(attributePaths = {"sender", "receiver", "group"})
    @Query("""
            select m from ChatMessage m
            where m.group is null
              and ((m.sender.id = :currentUserId and m.receiver.id = :otherUserId)
                   or (m.sender.id = :otherUserId and m.receiver.id = :currentUserId))
            order by m.createdTimestamp desc
            """)
    Page<ChatMessage> privateHistory(
            @Param("currentUserId") Long currentUserId,
            @Param("otherUserId") Long otherUserId,
            Pageable pageable
    );

    @EntityGraph(attributePaths = {"sender", "receiver", "group"})
    Page<ChatMessage> findByGroupIdOrderByCreatedTimestampDesc(Long groupId, Pageable pageable);
}
