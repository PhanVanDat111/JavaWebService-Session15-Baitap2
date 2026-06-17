package com.example.bt2;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    @PostMapping("/auth/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody Map<String, String> payload) {
        return ResponseEntity.ok(Map.of("message", "Public register endpoint", "username", payload.getOrDefault("username", "")));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> payload) {
        return ResponseEntity.ok(Map.of("message", "Public login endpoint", "username", payload.getOrDefault("username", "")));
    }

    @GetMapping("/customers")
    public ResponseEntity<Map<String, String>> customers() {
        return ResponseEntity.ok(Map.of("message", "Protected customer API"));
    }
}
