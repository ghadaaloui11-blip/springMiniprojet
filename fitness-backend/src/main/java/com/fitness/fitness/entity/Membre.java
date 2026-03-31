package com.fitness.fitness.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "membres")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Membre extends Utilisateur {

    private LocalDate dateInscription = LocalDate.now();

    @JsonIgnore
    @OneToMany(mappedBy = "membre", cascade = CascadeType.ALL)
    private List<Abonnement> abonnements;

    @JsonIgnore
    @OneToMany(mappedBy = "membre", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

    @JsonIgnore
    @OneToMany(mappedBy = "membre", cascade = CascadeType.ALL)
    private List<Progression> progressions;
}