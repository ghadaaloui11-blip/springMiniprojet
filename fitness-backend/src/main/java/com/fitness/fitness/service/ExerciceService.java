package com.fitness.fitness.service;

import com.fitness.fitness.dto.request.ExerciceRequest;
import com.fitness.fitness.entity.Exercice;
import com.fitness.fitness.entity.Seance;
import com.fitness.fitness.exception.ResourceNotFoundException;
import com.fitness.fitness.repository.ExerciceRepository;
import com.fitness.fitness.repository.SeanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciceService {

    private final ExerciceRepository exerciceRepository;
    private final SeanceRepository seanceRepository;

    public Exercice ajouter(ExerciceRequest request) {
        Seance seance = seanceRepository.findById(request.getSeanceId())
                .orElseThrow(() -> new ResourceNotFoundException("Séance non trouvée."));
        Exercice e = new Exercice();
        e.setNom(request.getNom());
        e.setDescription(request.getDescription());
        e.setRepetitions(request.getRepetitions());
        e.setDuree(request.getDuree());
        e.setSeance(seance);
        return exerciceRepository.save(e);
    }

    public List<Exercice> getBySeance(Long seanceId) {
        Seance seance = seanceRepository.findById(seanceId)
                .orElseThrow(() -> new ResourceNotFoundException("Séance non trouvée."));
        return exerciceRepository.findBySeance(seance);
    }

    public void supprimer(Long id) {
        exerciceRepository.deleteById(id);
    }
}