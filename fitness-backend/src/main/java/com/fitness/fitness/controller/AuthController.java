package com.fitness.fitness.controller;

import com.fitness.fitness.dto.request.LoginRequest;
import com.fitness.fitness.dto.request.RegisterRequest;
import com.fitness.fitness.dto.response.ApiResponse;
import com.fitness.fitness.dto.response.AuthResponse;
import com.fitness.fitness.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(
            @Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Inscription réussie.",
                authService.register(request)));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Connexion réussie.",
                authService.login(request)));
    }
}