package com.spring.security.service;

import com.spring.security.entity.UserEntity;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    UserEntity findByUsername(String username);
    void createUser(String username, String password, String role);
}