package com.fitness.fitness.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ExerciceRequest {
    @NotBlank private String nom;
    private String description;
    private Integer repetitions;
    private Integer duree;
    @NotNull private Long seanceId;
}