package com.fitness.fitness.repository;

import com.fitness.fitness.entity.Exercice;
import com.fitness.fitness.entity.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExerciceRepository extends JpaRepository<Exercice, Long> {
    List<Exercice> findBySeance(Seance seance);
}