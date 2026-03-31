package com.fitness.fitness.controller;

import com.fitness.fitness.dto.request.ExerciceRequest;
import com.fitness.fitness.dto.response.ApiResponse;
import com.fitness.fitness.entity.Exercice;
import com.fitness.fitness.service.ExerciceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/exercices")
@RequiredArgsConstructor
public class ExerciceController {

    private final ExerciceService exerciceService;

    @PostMapping
    @PreAuthorize("hasRole('COACH')")
    public ResponseEntity<ApiResponse<Exercice>> ajouter(
            @Valid @RequestBody ExerciceRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Exercice ajouté.",
                exerciceService.ajouter(request)));
    }

    @GetMapping("/seance/{seanceId}")
    public ResponseEntity<ApiResponse<List<Exercice>>> getBySeance(
            @PathVariable Long seanceId) {
        return ResponseEntity.ok(ApiResponse.ok("OK",
                exerciceService.getBySeance(seanceId)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('COACH')")
    public ResponseEntity<ApiResponse<Void>> supprimer(@PathVariable Long id) {
        exerciceService.supprimer(id);
        return ResponseEntity.ok(ApiResponse.ok("Exercice supprimé.", null));
    }
}