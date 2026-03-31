package com.fitness.fitness.dto.request;

import com.fitness.fitness.types.RoleEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank private String nom;
    @NotBlank private String prenom;
    @Email @NotBlank private String email;
    @NotBlank private String motDePasse;
    @NotNull private RoleEnum role;
    private String specialite;
}