package com.slp.sarees;

import com.slp.sarees.model.User;
import com.slp.sarees.repository.UserRepository;
import com.slp.sarees.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .email("test@example.com")
                .password("password123")
                .fullName("Test User")
                .build();
    }

    @Test
    void testAuthenticate_Success() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        Optional<User> result = userService.authenticate("test@example.com", "password123");

        assertTrue(result.isPresent());
        assertEquals("Test User", result.get().getFullName());
        verify(userRepository, times(1)).findByEmail("test@example.com");
    }

    @Test
    void testAuthenticate_WrongPassword() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        Optional<User> result = userService.authenticate("test@example.com", "wrong_pass");

        assertTrue(result.isEmpty());
    }

    @Test
    void testRegisterUser_DuplicateEmail() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        assertThrows(RuntimeException.class, () -> {
            userService.registerUser(testUser);
        });
    }
}
