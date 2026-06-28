package com.example.chat;

import com.example.chat.dto.RegisterRequest;
import com.example.chat.repository.UserRepository;
import com.example.chat.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AuthServiceTests {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    @Test
    void registersUserWithEncryptedPassword() {
        authService.register(new RegisterRequest("service-user", "service@example.com", "password"));

        assertThat(userRepository.findByUsername("service-user")).isPresent();
        assertThat(userRepository.findByUsername("service-user").orElseThrow().getPassword()).isNotEqualTo("password");
    }
}
