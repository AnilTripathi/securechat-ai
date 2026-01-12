package com.spring.security.service;

import org.springframework.stereotype.Service;

@Service
public interface AIService {
    String chat(String message);
}