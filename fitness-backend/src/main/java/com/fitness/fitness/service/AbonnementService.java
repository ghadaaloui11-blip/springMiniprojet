package com.fitness.fitness.service;

import com.fitness.fitness.dto.request.AbonnementRequest;
import com.fitness.fitness.entity.Abonnement;
import com.fitness.fitness.entity.Membre;
import com.fitness.fitness.exception.BadRequestException;
import com.fitness.fitness.exception.ResourceNotFoundException;
import com.fitness.fitness.repository.AbonnementRepository;
import com.fitness.fitness.repository.MembreRepository;
import com.fitness.fitness.types.StatutAbonnement;
import com.fitness.fitness.types.TypeAbonnement;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AbonnementService {

    private final AbonnementRepository abonnementRepository;
    private final MembreRepository membreRepository;

    public Abonnement souscrire(Long membreId, AbonnementRequest request) {
        Membre membre = membreRepository.findById(membreId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre non trouvé."));

        abonnementRepository.findByMembreAndStatut(membre, StatutAbonnement.ACTIF)
                .ifPresent(a -> { throw new BadRequestException("Vous avez déjà un abonnement actif."); });

        Abonnement abonnement = new Abonnement();
        abonnement.setMembre(membre);
        abonnement.setType(request.getType());
        abonnement.setDateDebut(LocalDate.now());
        abonnement.setDateFin(calculateDateFin(request.getType()));
        abonnement.setStatut(StatutAbonnement.ACTIF);
        return abonnementRepository.save(abonnement);
    }

    public List<Abonnement> getMesAbonnements(Long membreId) {
        Membre membre = membreRepository.findById(membreId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre non trouvé."));
        return abonnementRepository.findByMembre(membre);
    }

    public Abonnement getAbonnementActif(Long membreId) {
        Membre membre = membreRepository.findById(membreId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre non trouvé."));
        return abonnementRepository.findByMembreAndStatut(membre, StatutAbonnement.ACTIF)
                .orElseThrow(() -> new ResourceNotFoundException("Aucun abonnement actif."));
    }

    private LocalDate calculateDateFin(TypeAbonnement type) {
        return switch (type) {
            case MENSUEL -> LocalDate.now().plusMonths(1);
            case TRIMESTRIEL -> LocalDate.now().plusMonths(3);
            case ANNUEL -> LocalDate.now().plusYears(1);
        };
    }
}