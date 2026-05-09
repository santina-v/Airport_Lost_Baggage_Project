package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

  private static List<Map<String, Object>> projects = new ArrayList<>();
  private static int nextId = 1;

  @PostMapping
  public ResponseEntity<Map<String, Object>> addProject(
      @RequestBody Map<String, Object> body) {

    Map<String, Object> project = new HashMap<>();
    project.put("id", nextId++);
    project.put("projectName", body.get("projectName"));
    project.put("description", body.get("description"));
    project.put("status", body.get("status"));

    projects.add(project);
    return new ResponseEntity<>(project, HttpStatus.CREATED);
  }

  @GetMapping
  public List<Map<String, Object>> getAllProjects() {
    return projects;
  }

  @GetMapping("/{id}")
  public Map<String, Object> getProjectById(@PathVariable int id) {
    return projects.stream()
        .filter(p -> p.get("id").equals(id))
        .findFirst()
        .orElse(null);
  }

  @PutMapping("/{id}")
  public Map<String, Object> updateProject(
      @PathVariable int id,
      @RequestBody Map<String, Object> body) {

    Map<String, Object> project = projects.stream()
        .filter(p -> p.get("id").equals(id))
        .findFirst()
        .orElse(null);
    
    if (project != null) {
      project.put("projectName", body.get("projectName"));
      project.put("description", body.get("description"));
      project.put("status", body.get("status"));
    }
    return project;
  }

  @GetMapping("/status/{status}")
  public ResponseEntity<?> getProjectsByStatus(@PathVariable String status) {
    List<Map<String, Object>> filteredProjects = projects.stream()
        .filter(p -> status.equals(p.get("status")))
        .collect(ArrayList::new, (list, item) -> list.add(item), (list1, list2) -> list1.addAll(list2));

    if (filteredProjects.isEmpty()) {
      return ResponseEntity
          .status(HttpStatus.NO_CONTENT)
          .body("No projects found with status: " + status);
    }

    return ResponseEntity.ok(filteredProjects);
  }
}





