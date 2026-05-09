package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    private static List<Map<String, Object>> users = new ArrayList<>();
    private static int nextId = 1;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> addUser(
        @RequestBody Map<String, Object> body) {
        Map<String, Object> user = new HashMap<>();
        user.put("id", nextId++);
        user.put("username", body.get("username"));
        user.put("email", body.get("email"));
        user.put("fullName", body.get("fullName"));
        user.put("role", body.get("role"));
        
        users.add(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }
    
    @GetMapping
    public List<Map<String, Object>> getAllUsers() {
        return users;
    }
    
    @GetMapping("/{id}")
    public Map<String, Object> getUserById(@PathVariable int id) {
        return users.stream()
            .filter(u -> u.get("id").equals(id))
            .findFirst()
            .orElse(null);
    }
    
    @PutMapping("/{id}")
    public Map<String, Object> updateUser(
        @PathVariable int id,
        @RequestBody Map<String, Object> body) {
        
        Map<String, Object> user = users.stream()
            .filter(u -> u.get("id").equals(id))
            .findFirst()
            .orElse(null);
        
        if (user != null) {
            user.put("username", body.get("username"));
            user.put("email", body.get("email"));
            user.put("fullName", body.get("fullName"));
            user.put("role", body.get("role"));
        }
        return user;
    }

    @GetMapping("/page/{page}/{size}")
    public Map<String, Object> getUsersWithPagination(@PathVariable int page, @PathVariable int size) {
        Map<String, Object> sort = new HashMap<>();
        sort.put("sorted", true);
        sort.put("unsorted", false);
        sort.put("empty", false);

        Map<String, Object> pageable = new HashMap<>();
        pageable.put("pageNumber", page);
        pageable.put("pageSize", size);
        pageable.put("sort", sort);

        Map<String, Object> response = new HashMap<>();
        response.put("content", users);
        response.put("pageable", pageable);
        response.put("totalElements", users.size());
        response.put("totalPages", (users.size() + size - 1) / size);

        return response;
    }
    
    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
        List<Map<String, Object>> filteredUsers = users.stream()
            .filter(u -> role.equals(u.get("role")))
            .collect(ArrayList::new, (list, item) -> list.add(item), (list1, list2) -> list1.addAll(list2));

        if (filteredUsers.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No users found with role: " + role);
        }

        return ResponseEntity.ok(filteredUsers);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        Map<String, Object> user = users.stream()
            .filter(u -> email.equals(u.get("email")))
            .findFirst()
            .orElse(null);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found with email: " + email);
        }

        return ResponseEntity.ok(user);
    }
}