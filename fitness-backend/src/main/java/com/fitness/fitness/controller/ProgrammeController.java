package com.fitness.fitness.controller;

import com.fitness.fitness.dto.request.ProgrammeRequest;
import com.fitness.fitness.dto.response.ApiResponse;
import com.fitness.fitness.entity.Programme;
import com.fitness.fitness.service.ProgrammeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/programmes")
@RequiredArgsConstructor
public class ProgrammeController {

    private final ProgrammeService programmeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Programme>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok("OK", programmeService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Programme>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("OK", programmeService.getById(id)));
    }

    @GetMapping("/coach/{coachId}")
    public ResponseEntity<ApiResponse<List<Programme>>> getByCoach(
            @PathVariable Long coachId) {
        return ResponseEntity.ok(ApiResponse.ok("OK",
                programmeService.getByCoach(coachId)));
    }

    @PostMapping("/coach/{coachId}")
    @PreAuthorize("hasRole('COACH')")
    public ResponseEntity<ApiResponse<Programme>> creer(
            @PathVariable Long coachId,
            @Valid @RequestBody ProgrammeRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Programme créé.",
                programmeService.creer(coachId, request)));
    }

    @PutMapping("/{programmeId}/coach/{coachId}")
    @PreAuthorize("hasRole('COACH')")
    public ResponseEntity<ApiResponse<Programme>> modifier(
            @PathVariable Long coachId,
            @PathVariable Long programmeId,
            @Valid @RequestBody ProgrammeRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Programme modifié.",
                programmeService.modifier(coachId, programmeId, request)));
    }

    @DeleteMapping("/{programmeId}/coach/{coachId}")
    @PreAuthorize("hasRole('COACH')")
    public ResponseEntity<ApiResponse<Void>> supprimer(
            @PathVariable Long coachId,
            @PathVariable Long programmeId) {
        programmeService.supprimer(coachId, programmeId);
        return ResponseEntity.ok(ApiResponse.ok("Programme supprimé.", null));
    }
}