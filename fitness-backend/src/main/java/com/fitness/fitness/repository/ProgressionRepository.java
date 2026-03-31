package com.fitness.fitness.repository;

import com.fitness.fitness.entity.Membre;
import com.fitness.fitness.entity.Progression;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgressionRepository extends JpaRepository<Progression, Long> {
    List<Progression> findByMembreOrderByDateAsc(Membre membre);
}