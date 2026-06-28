package com.example.chat.repository;

import com.example.chat.model.AppUser;
import com.example.chat.model.PresenceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    List<AppUser> findByPresenceStatus(PresenceStatus presenceStatus);
}
