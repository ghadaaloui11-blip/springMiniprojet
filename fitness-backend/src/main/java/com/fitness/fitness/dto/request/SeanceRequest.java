package com.fitness.fitness.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SeanceRequest {
    @NotBlank private String titre;
    private LocalDateTime dateHeure;
    private Integer duree;
    @NotNull private Long programmeId;
}