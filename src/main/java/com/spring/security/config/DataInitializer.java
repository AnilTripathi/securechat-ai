package com.spring.security.config;

import com.spring.security.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private UserService userService;
    
    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Create admin user if not exists
        if (userService.findByUsername("admin") == null) {
            userService.createUser("admin", "admin123", "ROLE_ADMIN");
        }
        
        // Create regular user if not exists
        if (userService.findByUsername("user") == null) {
            userService.createUser("user", "user123", "ROLE_USER");
        }
    }
}