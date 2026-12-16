package com.jr.arenagg.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Torneo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private double premio;

    // PASO 4: equipos inscritos en el torneo (muchos a muchos)
    // PASO 5: videojuego del torneo (muchos a uno)
}
