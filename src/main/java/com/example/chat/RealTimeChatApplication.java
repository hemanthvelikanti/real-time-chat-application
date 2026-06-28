package com.example.chat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RealTimeChatApplication {

    public static void main(String[] args) {

        SpringApplication.run(RealTimeChatApplication.class, args);
        System.out.println("real-time-chat-application started...");
    }
}
