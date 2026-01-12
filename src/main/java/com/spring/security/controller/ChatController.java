package com.spring.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.security.service.AIService;

@Controller
public class ChatController {

    private AIService  aiService;

    @Autowired
    public void setAiChatService(AIService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/chat")
    public String chatPage() {
        return "chat-professional";
    }

    @PostMapping("/chat")
    public String chat(@RequestParam String message, Model model) {
        String response = aiService.chat(message);
        model.addAttribute("userMessage", message);
        model.addAttribute("response", response);
        return "chat-professional";
    }
}