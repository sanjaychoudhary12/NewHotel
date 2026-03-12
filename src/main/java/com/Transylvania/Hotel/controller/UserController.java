package com.Transylvania.Hotel.controller;

import com.Transylvania.Hotel.entity.User;
import com.Transylvania.Hotel.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Tag(name = "Users", description = "Manage hotel users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create a new user")
    public User createUser(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String username,
                           @RequestParam String password) {
        return service.createUser(name, email, username, password);
    }

    @GetMapping
    @Operation(summary = "Get all users")
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Get user by ID")
    public User getUserById(@PathVariable String userId) {
        return service.getUserById(userId);
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get user by email")
    public User getUserByEmail(@PathVariable String email) {
        return service.getUserByEmail(email);
    }

    @PutMapping("/{userId}")
    @Operation(summary = "Update user")
    public User updateUser(@PathVariable String userId,
                           @RequestParam String name,
                           @RequestParam String email) {
        return service.updateUser(userId, name, email);
    }

    @DeleteMapping("/{userId}")
    @Operation(summary = "Delete user")
    public String deleteUser(@PathVariable String userId) {
        service.deleteUser(userId);
        return "User deleted successfully";
    }
}

