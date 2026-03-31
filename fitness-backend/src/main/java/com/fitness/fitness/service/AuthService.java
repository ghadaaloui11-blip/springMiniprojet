package com.fitness.fitness.service;

import com.fitness.fitness.dto.request.LoginRequest;
import com.fitness.fitness.dto.request.RegisterRequest;
import com.fitness.fitness.dto.response.AuthResponse;
import com.fitness.fitness.entity.*;
import com.fitness.fitness.exception.BadRequestException;
import com.fitness.fitness.repository.UtilisateurRepository;
import com.fitness.fitness.security.JwtUtils;
import com.fitness.fitness.types.RoleEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        if (utilisateurRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Cet email est déjà utilisé.");
        }

        Utilisateur user;
        if (request.getRole() == RoleEnum.MEMBRE) {
            user = new Membre();
        } else if (request.getRole() == RoleEnum.COACH) {
            Coach coach = new Coach();
            coach.setSpecialite(request.getSpecialite());
            user = coach;
        } else {
            user = new Administrateur();
        }

        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setEmail(request.getEmail());
        user.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        user.setRole(request.getRole());
        user.setActif(true);

        utilisateurRepository.save(user);
        String token = jwtUtils.generateToken(user);
        return new AuthResponse(token, user.getEmail(), user.getNom(),
                user.getPrenom(), user.getRole(), user.getId());
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getMotDePasse()));

        Utilisateur user = utilisateurRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Utilisateur non trouvé."));

        if (!user.isActif()) {
            throw new BadRequestException("Votre compte est désactivé.");
        }

        String token = jwtUtils.generateToken(user);
        return new AuthResponse(token, user.getEmail(), user.getNom(),
                user.getPrenom(), user.getRole(), user.getId());
    }
}