package com.example.event.service;

import com.example.event.model.User;
import com.example.event.repository.UserRepository;
import com.example.event.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthServiceImpl authService;

    @Test
    void registerUser_whenUsernameExists_throws() {
        User existing = new User();
        existing.setUsername("test");
        when(userRepository.findByUsername("test")).thenReturn(Optional.of(existing));

        User user = new User();
        user.setUsername("test");

        assertThrows(RuntimeException.class, () -> authService.registerUser(user));
    }

    @Test
    void login_wrongPassword_throws() {
        User stored = new User();
        stored.setUsername("user");
        stored.setPassword("secret");
        when(userRepository.findByUsername("user")).thenReturn(Optional.of(stored));

        assertThrows(RuntimeException.class, () -> authService.login("user", "wrong"));
    }

    @Test
    void login_success_returnsUser() {
        User stored = new User();
        stored.setUsername("user");
        stored.setPassword("secret");
        when(userRepository.findByUsername("user")).thenReturn(Optional.of(stored));

        User result = authService.login("user", "secret");
        assertNotNull(result);
    }
}
