package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;

@Service
public class UserService {
    private final List<User> users = new ArrayList<>();
    private long nextId = 1L;
    
    public User addUser(User user) {
        user.setUserId(nextId++);
        users.add(user);
        return user;
    }
    
    public List<User> getAllUsers() {
        return users;
    }
    
    public User getUserById(long id) {
        return users.stream()
            .filter(u -> u.getUserId() == id)
            .findFirst()
            .orElse(null);
    }

    public User updateUser(long id, User updatedUser) {
        User user = getUserById(id);
        if (user != null) {
            user.setUserName(updatedUser.getUserName());
            user.setEmail(updatedUser.getEmail());
            user.setFullName(updatedUser.getFullName());
            user.setRole(updatedUser.getRole());
        }
        return user;
    }
}
