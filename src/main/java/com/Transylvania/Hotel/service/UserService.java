package com.Transylvania.Hotel.service;

import com.Transylvania.Hotel.entity.User;
import com.Transylvania.Hotel.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUser(String name, String email,
                           String username, String password) {
        if (userRepository.existsByEmail(email)) {
            log.warn("Email already registered email={}", email);
            throw new RuntimeException("Email already registered");
        }
        if (userRepository.existsByUsername(username)) {
            log.warn("Username already taken username={}", username);
            throw new RuntimeException("Username already taken");
        }
        log.info("Creating user username={}", username);
        return userRepository.save(
                new User(name, email, username, passwordEncoder.encode(password))
        );
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.warn("User not found userId={}", userId);
                    return new RuntimeException("User not found");
                });
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.warn("User not found email={}", email);
                    return new RuntimeException("User not found");
                });
    }

    public User updateUser(String userId, String name, String email) {
        log.info("Updating user userId={}", userId);
        User user = getUserById(userId);
        user.setName(name);
        user.setEmail(email);
        return userRepository.save(user);
    }

    public void deleteUser(String userId) {
        log.info("Deleting user userId={}", userId);
        User user = getUserById(userId);
        userRepository.delete(user);
    }
}

