package com.fitness.fitness.dto.response;

import com.fitness.fitness.types.RoleEnum;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String email;
    private String nom;
    private String prenom;
    private RoleEnum role;
    private Long id;
}