package com.spring.security.controller;

import org.springframework.web.bind.annotation.*;

import com.spring.security.service.AIService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/ai")
@Tag(name = "AI Chat", description = "AI Chat API using OpenAI")
public class AiController {

    private final AIService aiService;

    public AiController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    @Operation(summary = "Chat with AI", description = "Send a message to AI and get response")
    public String chat(@Parameter(description = "Message to send to AI") @RequestBody String message) {
        return aiService.chat(message);
    }

    @GetMapping("/chat")
    @Operation(summary = "Chat with AI via GET", description = "Send a message to AI via query parameter")
    public String chatGet(@Parameter(description = "Message to send to AI") @RequestParam String message) {
        return aiService.chat(message);
    }
}