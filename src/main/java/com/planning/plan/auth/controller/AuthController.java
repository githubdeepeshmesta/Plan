package com.planning.plan.auth.controller;

import com.planning.plan.auth.dto.AuthResponse;
import com.planning.plan.auth.dto.LoginRequest;
import com.planning.plan.auth.dto.RegisterRequest;
import com.planning.plan.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        // JWT is stateless — client must discard the token
        return ResponseEntity.ok("Logged out successfully. Please discard your token.");
    }
}

