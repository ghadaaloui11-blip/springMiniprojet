package com.fitness.fitness.repository;

import com.fitness.fitness.entity.Abonnement;
import com.fitness.fitness.entity.Membre;
import com.fitness.fitness.types.StatutAbonnement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AbonnementRepository extends JpaRepository<Abonnement, Long> {
    List<Abonnement> findByMembre(Membre membre);
    Optional<Abonnement> findByMembreAndStatut(Membre membre, StatutAbonnement statut);
}