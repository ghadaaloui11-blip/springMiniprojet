package com.fitness.fitness.dto.request;

import com.fitness.fitness.types.NiveauEnum;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProgrammeRequest {
    @NotBlank private String titre;
    private String description;
    private NiveauEnum niveau;
}