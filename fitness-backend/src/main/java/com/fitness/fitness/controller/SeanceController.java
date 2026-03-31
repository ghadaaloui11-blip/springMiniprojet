package com.fitness.fitness.controller;

import com.fitness.fitness.dto.request.SeanceRequest;
import com.fitness.fitness.dto.response.ApiResponse;
import com.fitness.fitness.entity.Seance;
import com.fitness.fitness.service.SeanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/seances")
@RequiredArgsConstructor
public class SeanceController {

    private final SeanceService seanceService;

    @PostMapping
    @PreAuthorize("hasRole('COACH')")
    public ResponseEntity<ApiResponse<Seance>> ajouter(
            @Valid @RequestBody SeanceRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Séance ajoutée.",
                seanceService.ajouter(request)));
    }

    @GetMapping("/programme/{programmeId}")
    public ResponseEntity<ApiResponse<List<Seance>>> getByProgramme(
            @PathVariable Long programmeId) {
        return ResponseEntity.ok(ApiResponse.ok("OK",
                seanceService.getByProgramme(programmeId)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Seance>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("OK", seanceService.getById(id)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('COACH')")
    public ResponseEntity<ApiResponse<Void>> supprimer(@PathVariable Long id) {
        seanceService.supprimer(id);
        return ResponseEntity.ok(ApiResponse.ok("Séance supprimée.", null));
    }
}