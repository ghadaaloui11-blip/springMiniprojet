package com.fitness.fitness.repository;

import com.fitness.fitness.entity.Coach;
import com.fitness.fitness.entity.Programme;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgrammeRepository extends JpaRepository<Programme, Long> {
    List<Programme> findByCoach(Coach coach);
}