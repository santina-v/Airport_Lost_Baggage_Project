package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/api/ticket")
public class TicketController {
    
    private static List<Map<String, Object>> tickets = new ArrayList<>();
    private static int nextId = 1;
    
    @GetMapping
    public ResponseEntity<?> getAllTickets() {
        if (tickets.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTicketById(@PathVariable long id) {
        Map<String, Object> ticket = tickets.stream()
            .filter(t -> t.get("id").equals((int) id))
            .findFirst()
            .orElse(null);
        
        if (ticket == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(ticket);
    }
    
    @PostMapping
    public ResponseEntity<?> createTicket(@RequestBody Map<String, Object> body) {
        if (body == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        
        Map<String, Object> ticket = new HashMap<>();
        ticket.put("id", nextId++);
        ticket.putAll(body);
        
        tickets.add(ticket);
        return new ResponseEntity<>(ticket, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTicket(@PathVariable long id, @RequestBody Map<String, Object> body) {
        Map<String, Object> ticket = tickets.stream()
            .filter(t -> t.get("id").equals((int) id))
            .findFirst()
            .orElse(null);
        
        if (ticket == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        ticket.putAll(body);
        return ResponseEntity.ok(ticket);
    }
}