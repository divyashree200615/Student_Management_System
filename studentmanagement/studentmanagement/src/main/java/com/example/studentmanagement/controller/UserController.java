package com.example.studentmanagement.controller;

import org.springframework.web.bind.annotation.*;
import com.example.studentmanagement.entity.User;
import com.example.studentmanagement.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Register API
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    // Login API
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User u = userService.login(user.getUsername(), user.getPassword());
        return (u != null) ? "Login Successful" : "Invalid Username or Password";
    }
}
