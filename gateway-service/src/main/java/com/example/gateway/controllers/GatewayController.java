package com.example.gateway.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class GatewayController {
    
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> info = new HashMap<>();
        info.put("service", "API Gateway");
        info.put("port", 8888);
        info.put("status", "Running");
        info.put("endpoints", Map.of(
            "client-service", "http://localhost:8888/SERVICE-CLIENT/api/client",
            "car-service", "http://localhost:8888/SERVICE-CAR/api/car",
            "eureka-dashboard", "http://localhost:8761"
        ));
        info.put("usage", "Accédez aux services via: http://localhost:8888/{SERVICE-NAME}/api/{resource}");
        
        return ResponseEntity.ok(info);
    }
}

