package com.fitness.fitness.controller;

import com.fitness.fitness.dto.request.ProgressionRequest;
import com.fitness.fitness.dto.response.ApiResponse;
import com.fitness.fitness.entity.Progression;
import com.fitness.fitness.service.ProgressionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/membre/progression")
@RequiredArgsConstructor
public class ProgressionController {

    private final ProgressionService progressionService;

    @PostMapping("/{membreId}")
    @PreAuthorize("hasRole('MEMBRE')")
    public ResponseEntity<ApiResponse<Progression>> enregistrer(
            @PathVariable Long membreId,
            @RequestBody ProgressionRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Progression enregistrée.",
                progressionService.enregistrer(membreId, request)));
    }

    @GetMapping("/{membreId}")
    @PreAuthorize("hasRole('MEMBRE')")
    public ResponseEntity<ApiResponse<List<Progression>>> getMesProgressions(
            @PathVariable Long membreId) {
        return ResponseEntity.ok(ApiResponse.ok("OK",
                progressionService.getMesProgressions(membreId)));
    }
}