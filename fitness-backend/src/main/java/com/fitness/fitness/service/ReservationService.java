package com.fitness.fitness.service;

import com.fitness.fitness.dto.request.ReservationRequest;
import com.fitness.fitness.entity.*;
import com.fitness.fitness.exception.AccessDeniedException;
import com.fitness.fitness.exception.BadRequestException;
import com.fitness.fitness.exception.ResourceNotFoundException;
import com.fitness.fitness.repository.*;
import com.fitness.fitness.types.StatutAbonnement;
import com.fitness.fitness.types.StatutReservation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final MembreRepository membreRepository;
    private final SeanceRepository seanceRepository;
    private final AbonnementRepository abonnementRepository;

    public Reservation reserver(Long membreId, ReservationRequest request) {
        Membre membre = membreRepository.findById(membreId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre non trouvé."));

        abonnementRepository.findByMembreAndStatut(membre, StatutAbonnement.ACTIF)
                .orElseThrow(() -> new BadRequestException("Abonnement actif requis."));

        Seance seance = seanceRepository.findById(request.getSeanceId())
                .orElseThrow(() -> new ResourceNotFoundException("Séance non trouvée."));

        Reservation r = new Reservation();
        r.setMembre(membre);
        r.setSeance(seance);
        r.setStatut(StatutReservation.EN_ATTENTE);
        r.setDateReservation(LocalDateTime.now());
        return reservationRepository.save(r);
    }

    public Reservation changerStatut(Long reservationId, StatutReservation statut) {
        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Réservation non trouvée."));
        r.setStatut(statut);
        return reservationRepository.save(r);
    }

    public Reservation annuler(Long membreId, Long reservationId) {
        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Réservation non trouvée."));
        if (!r.getMembre().getId().equals(membreId))
            throw new AccessDeniedException("Vous ne pouvez annuler que vos réservations.");
        if (r.getStatut() == StatutReservation.ACCEPTEE) {
            LocalDateTime seanceTime = r.getSeance().getDateHeure();
            if (seanceTime != null && LocalDateTime.now().isAfter(seanceTime.minusHours(24)))
                throw new BadRequestException("Annulation impossible moins de 24h avant la séance.");
        }
        r.setStatut(StatutReservation.ANNULEE);
        return reservationRepository.save(r);
    }

    public List<Reservation> getByMembre(Long membreId) {
        Membre membre = membreRepository.findById(membreId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre non trouvé."));
        return reservationRepository.findByMembre(membre);
    }

    public List<Reservation> getBySeance(Long seanceId) {
        Seance seance = seanceRepository.findById(seanceId)
                .orElseThrow(() -> new ResourceNotFoundException("Séance non trouvée."));
        return reservationRepository.findBySeance(seance);
    }
}