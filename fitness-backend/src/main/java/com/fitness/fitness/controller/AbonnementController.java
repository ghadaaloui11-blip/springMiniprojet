package com.fitness.fitness.controller;

import com.fitness.fitness.dto.request.AbonnementRequest;
import com.fitness.fitness.dto.response.ApiResponse;
import com.fitness.fitness.entity.Abonnement;
import com.fitness.fitness.service.AbonnementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/membre/abonnements")
@RequiredArgsConstructor
public class AbonnementController {

    private final AbonnementService abonnementService;

    @PostMapping("/souscrire/{membreId}")
    @PreAuthorize("hasRole('MEMBRE')")
    public ResponseEntity<ApiResponse<Abonnement>> souscrire(
            @PathVariable Long membreId,
            @Valid @RequestBody AbonnementRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Abonnement souscrit.",
                abonnementService.souscrire(membreId, request)));
    }

    @GetMapping("/{membreId}")
    @PreAuthorize("hasRole('MEMBRE')")
    public ResponseEntity<ApiResponse<List<Abonnement>>> getMesAbonnements(
            @PathVariable Long membreId) {
        return ResponseEntity.ok(ApiResponse.ok("OK",
                abonnementService.getMesAbonnements(membreId)));
    }

    @GetMapping("/{membreId}/actif")
    @PreAuthorize("hasRole('MEMBRE')")
    public ResponseEntity<ApiResponse<Abonnement>> getActif(
            @PathVariable Long membreId) {
        return ResponseEntity.ok(ApiResponse.ok("OK",
                abonnementService.getAbonnementActif(membreId)));
    }
}