package com.fitness.fitness.dto.request;

import com.fitness.fitness.types.TypeAbonnement;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AbonnementRequest {
    @NotNull private TypeAbonnement type;
}