package com.demo.ai.controller;

import com.demo.ai.service.ReactiveAIService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@Controller
@RequestMapping("/stream")
public class StreamChatController {

    private final ReactiveAIService reactiveAIService;

    public StreamChatController(ReactiveAIService reactiveAIService) {
        this.reactiveAIService = reactiveAIService;
    }

    @GetMapping("/chat")
    public String streamChatPage() {
        return "stream-chat";
    }

    @PostMapping(value = "/api/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    @ResponseBody
    public Flux<String> streamChat(@RequestParam String message) {
        return reactiveAIService.chatStream(message);
    }
}