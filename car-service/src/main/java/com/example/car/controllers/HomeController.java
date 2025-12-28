package com.example.car.controllers;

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
        info.put("service", "Car Service");
        info.put("port", 8082);
        info.put("status", "Running");
        info.put("endpoints", Map.of(
            "GET /api/car", "Récupère toutes les voitures avec détails clients",
            "GET /api/car/{id}", "Récupère une voiture par ID avec détails client"
        ));
        return ResponseEntity.ok(info);
    }
}

