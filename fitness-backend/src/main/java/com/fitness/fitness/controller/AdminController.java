package com.fitness.fitness.controller;

import com.fitness.fitness.dto.response.ApiResponse;
import com.fitness.fitness.entity.Utilisateur;
import com.fitness.fitness.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/utilisateurs")
    public ResponseEntity<ApiResponse<List<Utilisateur>>> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.ok("OK", adminService.getAllUsers()));
    }

    @PutMapping("/utilisateurs/{id}/toggle")
    public ResponseEntity<ApiResponse<Utilisateur>> toggleActif(@PathVariable Long id) {
        Utilisateur user = adminService.toggleActif(id);
        String msg = user.isActif() ? "Compte activé." : "Compte désactivé.";
        return ResponseEntity.ok(ApiResponse.ok(msg, user));
    }

    @GetMapping("/utilisateurs/{id}")
    public ResponseEntity<ApiResponse<Utilisateur>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("OK", adminService.getById(id)));
    }
}