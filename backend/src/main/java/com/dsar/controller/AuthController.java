package com.dsar.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> getCurrentUser(Authentication auth) {
        Map<String, Object> response = new HashMap<>();
        if (auth != null) {
            response.put("username", auth.getName());
            response.put("roles", auth.getAuthorities().stream()
                    .map(a -> a.getAuthority().replace("ROLE_", ""))
                    .toList());
            response.put("authenticated", true);
        } else {
            response.put("authenticated", false);
        }
        return ResponseEntity.ok(response);
    }
}
