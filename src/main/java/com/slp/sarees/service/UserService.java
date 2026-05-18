package com.slp.sarees.service;

import com.slp.sarees.model.User;
import com.slp.sarees.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final UserRepository userRepository;

    public User registerUser(User user) {
        log.info("Registering new user with email: {}", user.getEmail());
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        return userRepository.save(user);
    }

    public Optional<User> authenticate(String email, String password) {
        log.info("Attempting authentication for email: {}", email);
        return userRepository.findByEmail(email)
                .filter(user -> user.getPassword().equals(password));
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
