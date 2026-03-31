package com.fitness.fitness.controller;

import com.fitness.fitness.dto.request.ReservationRequest;
import com.fitness.fitness.dto.response.ApiResponse;
import com.fitness.fitness.entity.Reservation;
import com.fitness.fitness.service.ReservationService;
import com.fitness.fitness.types.StatutReservation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping("/membre/{membreId}")
    @PreAuthorize("hasRole('MEMBRE')")
    public ResponseEntity<ApiResponse<Reservation>> reserver(
            @PathVariable Long membreId,
            @Valid @RequestBody ReservationRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Réservation envoyée.",
                reservationService.reserver(membreId, request)));
    }

    @PutMapping("/{reservationId}/statut")
    @PreAuthorize("hasRole('COACH')")
    public ResponseEntity<ApiResponse<Reservation>> changerStatut(
            @PathVariable Long reservationId,
            @RequestParam StatutReservation statut) {
        return ResponseEntity.ok(ApiResponse.ok("Statut mis à jour.",
                reservationService.changerStatut(reservationId, statut)));
    }

    @PutMapping("/{reservationId}/annuler/{membreId}")
    @PreAuthorize("hasRole('MEMBRE')")
    public ResponseEntity<ApiResponse<Reservation>> annuler(
            @PathVariable Long membreId,
            @PathVariable Long reservationId) {
        return ResponseEntity.ok(ApiResponse.ok("Réservation annulée.",
                reservationService.annuler(membreId, reservationId)));
    }

    @GetMapping("/membre/{membreId}")
    @PreAuthorize("hasAnyRole('MEMBRE','ADMIN')")
    public ResponseEntity<ApiResponse<List<Reservation>>> getByMembre(
            @PathVariable Long membreId) {
        return ResponseEntity.ok(ApiResponse.ok("OK",
                reservationService.getByMembre(membreId)));
    }

    @GetMapping("/seance/{seanceId}")
    @PreAuthorize("hasAnyRole('COACH','ADMIN')")
    public ResponseEntity<ApiResponse<List<Reservation>>> getBySeance(
            @PathVariable Long seanceId) {
        return ResponseEntity.ok(ApiResponse.ok("OK",
                reservationService.getBySeance(seanceId)));
    }
}