package tn.isetn.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "http://localhost:3000")
public class TestController {

    @PostMapping("/profile")
    public ResponseEntity<String> testProfile(@RequestBody Map<String, Object> request) {
        System.out.println("🎯 TEST - Données reçues: " + request);
        return ResponseEntity.ok("{\"message\": \"Test réussi!\", \"data\": " + request.toString() + "}");
    }

    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("{\"message\": \"Backend fonctionne!\"}");
    }
}