package com.Transylvania.Hotel.service;

import com.Transylvania.Hotel.dto.AuthRequest;
import com.Transylvania.Hotel.dto.AuthResponse;
import com.Transylvania.Hotel.entity.User;
import com.Transylvania.Hotel.repository.UserRepository;
import com.Transylvania.Hotel.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    // Add EmailService dependency
    private final EmailService emailService;

    public AuthService(UserRepository userRepository,
                       JwtUtil jwtUtil,
                       PasswordEncoder passwordEncoder,
                       EmailService emailService) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    public AuthResponse register(String name, String email,
                                 String username, String password) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already taken");
        }
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User(name, email, username,
                passwordEncoder.encode(password));
        userRepository.save(user);
        log.info("User registered username={}", username);

        // ✅ send welcome email
        emailService.sendWelcomeEmail(email, name);

        String token = jwtUtil.generateToken(username, user.getRole().name());
        return new AuthResponse(token, username, user.getRole().name());
    }

    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> {
                    log.warn("Login failed - username not found={}", request.getUsername());
                    return new RuntimeException("Invalid username or password");
                });

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            log.warn("Login failed - wrong password username={}", request.getUsername());
            throw new RuntimeException("Invalid username or password");
        }

        log.info("User logged in username={}", request.getUsername());
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
        return new AuthResponse(token, user.getUsername(), user.getRole().name());
    }
}

