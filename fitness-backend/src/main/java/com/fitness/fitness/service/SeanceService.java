package com.fitness.fitness.service;

import com.fitness.fitness.dto.request.SeanceRequest;
import com.fitness.fitness.entity.Programme;
import com.fitness.fitness.entity.Seance;
import com.fitness.fitness.exception.ResourceNotFoundException;
import com.fitness.fitness.repository.ProgrammeRepository;
import com.fitness.fitness.repository.SeanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeanceService {

    private final SeanceRepository seanceRepository;
    private final ProgrammeRepository programmeRepository;

    public Seance ajouter(SeanceRequest request) {
        Programme programme = programmeRepository.findById(request.getProgrammeId())
                .orElseThrow(() -> new ResourceNotFoundException("Programme non trouvé."));
        Seance s = new Seance();
        s.setTitre(request.getTitre());
        s.setDateHeure(request.getDateHeure());
        s.setDuree(request.getDuree());
        s.setProgramme(programme);
        return seanceRepository.save(s);
    }

    public List<Seance> getByProgramme(Long programmeId) {
        Programme programme = programmeRepository.findById(programmeId)
                .orElseThrow(() -> new ResourceNotFoundException("Programme non trouvé."));
        return seanceRepository.findByProgramme(programme);
    }

    public Seance getById(Long id) {
        return seanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Séance non trouvée."));
    }

    public void supprimer(Long id) {
        Seance s = seanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Séance non trouvée."));
        seanceRepository.delete(s);
    }
}