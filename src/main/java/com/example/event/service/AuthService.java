package com.example.event.service;

import com.example.event.model.User;

public interface AuthService {
    User registerUser(User user);
    User login(String username, String password);
    User findById(Long userId);
}
