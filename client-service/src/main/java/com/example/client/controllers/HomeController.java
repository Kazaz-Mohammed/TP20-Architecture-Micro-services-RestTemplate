package com.example.client.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> info = new HashMap<>();
        info.put("service", "Client Service");
        info.put("port", 8081);
        info.put("status", "Running");
        info.put("endpoints", Map.of(
            "GET /api/client", "Récupère tous les clients",
            "GET /api/client/{id}", "Récupère un client par ID",
            "POST /api/client", "Crée un nouveau client"
        ));
        return ResponseEntity.ok(info);
    }
}

