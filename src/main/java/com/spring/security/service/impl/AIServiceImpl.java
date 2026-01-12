package com.spring.security.service.impl;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.security.service.AIService;

@Service
public class AIServiceImpl implements AIService {
    
    private ChatClient chatClient;

    @Autowired
    public void setChatClient(ChatClient chatClient) {
        this.chatClient = chatClient;
    }
    
    @Override
    public String chat(String message) {
        return chatClient.prompt(message).call().content();
    }
}
