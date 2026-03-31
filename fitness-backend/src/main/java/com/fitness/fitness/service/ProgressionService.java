package com.fitness.fitness.service;

import com.fitness.fitness.dto.request.ProgressionRequest;
import com.fitness.fitness.entity.Membre;
import com.fitness.fitness.entity.Progression;
import com.fitness.fitness.exception.ResourceNotFoundException;
import com.fitness.fitness.repository.MembreRepository;
import com.fitness.fitness.repository.ProgressionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProgressionService {

    private final ProgressionRepository progressionRepository;
    private final MembreRepository membreRepository;

    public Progression enregistrer(Long membreId, ProgressionRequest request) {
        Membre membre = membreRepository.findById(membreId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre non trouvé."));
        Progression p = new Progression();
        p.setMembre(membre);
        p.setPoids(request.getPoids());
        p.setPerformance(request.getPerformance());
        p.setDate(LocalDateTime.now());
        return progressionRepository.save(p);
    }

    public List<Progression> getMesProgressions(Long membreId) {
        Membre membre = membreRepository.findById(membreId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre non trouvé."));
        return progressionRepository.findByMembreOrderByDateAsc(membre);
    }
}