package com.fitness.fitness.repository;

import com.fitness.fitness.entity.Membre;
import com.fitness.fitness.entity.Reservation;
import com.fitness.fitness.entity.Seance;
import com.fitness.fitness.types.StatutReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByMembre(Membre membre);
    List<Reservation> findBySeance(Seance seance);
    List<Reservation> findBySeanceAndStatut(Seance seance, StatutReservation statut);
    List<Reservation> findByMembreAndStatut(Membre membre, StatutReservation statut);
}