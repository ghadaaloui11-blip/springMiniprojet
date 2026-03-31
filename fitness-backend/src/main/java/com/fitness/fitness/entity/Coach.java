package com.fitness.fitness.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name = "coachs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Coach extends Utilisateur {

    private String specialite;
    @JsonIgnore
    @OneToMany(mappedBy = "coach", cascade = CascadeType.ALL)
    private List<Programme> programmes;
}