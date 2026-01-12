package com.spring.security.service;

import reactor.core.publisher.Flux;

public interface ReactiveAIService {
    Flux<String> chatStream(String message);
}