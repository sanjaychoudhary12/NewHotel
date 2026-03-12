package com.Transylvania.Hotel.controller;

import com.Transylvania.Hotel.dto.AuthRequest;
import com.Transylvania.Hotel.dto.AuthResponse;
import com.Transylvania.Hotel.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "Register and login")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public AuthResponse register(@RequestParam String name,
                                 @RequestParam String email,
                                 @RequestParam String username,
                                 @RequestParam String password) {
        return authService.register(name, email, username, password);
    }

    @PostMapping("/login")
    @Operation(summary = "Login and get JWT token")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }

}
