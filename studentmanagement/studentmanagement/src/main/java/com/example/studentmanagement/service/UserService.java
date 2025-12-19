package com.example.studentmanagement.service;

import org.springframework.stereotype.Service;
import com.example.studentmanagement.entity.User;
import com.example.studentmanagement.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register user
    public User register(User user) {
        return userRepository.save(user);
    }

    // Login user
    public User login(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }
}
