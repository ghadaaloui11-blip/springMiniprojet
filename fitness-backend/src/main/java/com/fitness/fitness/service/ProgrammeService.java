package com.fitness.fitness.service;

import com.fitness.fitness.dto.request.ProgrammeRequest;
import com.fitness.fitness.entity.Coach;
import com.fitness.fitness.entity.Programme;
import com.fitness.fitness.exception.AccessDeniedException;
import com.fitness.fitness.exception.ResourceNotFoundException;
import com.fitness.fitness.repository.CoachRepository;
import com.fitness.fitness.repository.ProgrammeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProgrammeService {

    private final ProgrammeRepository programmeRepository;
    private final CoachRepository coachRepository;

    public Programme creer(Long coachId, ProgrammeRequest request) {
        Coach coach = coachRepository.findById(coachId)
                .orElseThrow(() -> new ResourceNotFoundException("Coach non trouvé."));
        Programme p = new Programme();
        p.setTitre(request.getTitre());
        p.setDescription(request.getDescription());
        p.setNiveau(request.getNiveau());
        p.setCoach(coach);
        return programmeRepository.save(p);
    }

    public List<Programme> getAll() {
        return programmeRepository.findAll();
    }

    public List<Programme> getByCoach(Long coachId) {
        Coach coach = coachRepository.findById(coachId)
                .orElseThrow(() -> new ResourceNotFoundException("Coach non trouvé."));
        return programmeRepository.findByCoach(coach);
    }

    public Programme getById(Long id) {
        return programmeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Programme non trouvé."));
    }

    public Programme modifier(Long coachId, Long programmeId, ProgrammeRequest request) {
        Programme p = programmeRepository.findById(programmeId)
                .orElseThrow(() -> new ResourceNotFoundException("Programme non trouvé."));
        if (!p.getCoach().getId().equals(coachId))
            throw new AccessDeniedException("Vous ne pouvez modifier que vos propres programmes.");
        p.setTitre(request.getTitre());
        p.setDescription(request.getDescription());
        p.setNiveau(request.getNiveau());
        return programmeRepository.save(p);
    }

    public void supprimer(Long coachId, Long programmeId) {
        Programme p = programmeRepository.findById(programmeId)
                .orElseThrow(() -> new ResourceNotFoundException("Programme non trouvé."));
        if (!p.getCoach().getId().equals(coachId))
            throw new AccessDeniedException("Vous ne pouvez supprimer que vos propres programmes.");
        programmeRepository.delete(p);
    }
}