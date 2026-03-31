package com.fitness.fitness.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exercices")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Exercice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(length = 500)
    private String description;

    private Integer repetitions;
    private Integer duree;

    @ManyToOne
    @JoinColumn(name = "seance_id", nullable = false)
    private Seance seance;
}