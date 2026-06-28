package com.example.chat;

import com.example.chat.model.AppUser;
import com.example.chat.model.PresenceStatus;
import com.example.chat.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserRepositoryTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    void findsUserByUsername() {
        AppUser user = new AppUser();
        user.setUsername("repo-user");
        user.setEmail("repo@example.com");
        user.setPassword("encoded");
        user.setPresenceStatus(PresenceStatus.OFFLINE);

        userRepository.save(user);

        assertThat(userRepository.findByUsername("repo-user")).isPresent();
    }
}
