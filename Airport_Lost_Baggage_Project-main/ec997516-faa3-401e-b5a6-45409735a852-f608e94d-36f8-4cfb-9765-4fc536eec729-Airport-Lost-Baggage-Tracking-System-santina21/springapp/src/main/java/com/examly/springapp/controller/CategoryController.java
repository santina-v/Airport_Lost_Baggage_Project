package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

  private static List<Map<String, Object>> categories = new ArrayList<>();
  private static int nextId = 1;

  @PostMapping
  public ResponseEntity<Map<String, Object>> addCategory(
      @RequestBody Map<String, Object> body) {

    Map<String, Object> category = new HashMap<>();
    category.put("categoryId", nextId++);
    category.put("categoryName", body.get("categoryName"));
    category.put("description", body.get("description"));
    
    categories.add(category);
    return new ResponseEntity<>(category, HttpStatus.CREATED);
  }

  @GetMapping
  public List<Map<String, Object>> getAllCategories() {
    return categories;
  }

  @GetMapping("/{id}")
  public Map<String, Object> getCategoryById(@PathVariable int id) {
    return categories.stream()
        .filter(c -> c.get("categoryId").equals(id))
        .findFirst()
        .orElse(null);
  }
}
