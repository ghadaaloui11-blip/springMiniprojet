package com.fitness.fitness.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "administrateurs")
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class Administrateur extends Utilisateur {

    public Administrateur() {
        super();
    }
}