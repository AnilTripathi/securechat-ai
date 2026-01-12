package com.spring.security.service.impl;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.security.service.ReactiveAIService;

import reactor.core.publisher.Flux;

import java.time.Duration;

@Service
public class ReactiveAIServiceImpl implements ReactiveAIService {

     private ChatClient chatClient;

    @Autowired
    public void setChatClient(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public Flux<String> chatStream(String message) {
        return chatClient.prompt(message).stream().content()
                .delayElements(Duration.ofMillis(50)); // Simulate streaming delay
    }
}