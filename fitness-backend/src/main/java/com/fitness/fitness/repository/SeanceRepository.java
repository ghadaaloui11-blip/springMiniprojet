package com.fitness.fitness.repository;

import com.fitness.fitness.entity.Programme;
import com.fitness.fitness.entity.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeanceRepository extends JpaRepository<Seance, Long> {
    List<Seance> findByProgramme(Programme programme);
}