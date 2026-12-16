package com.jr.arenagg.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private String pais;

    // PASO 2: ver la lista de jugadores desde el equipo (las dos partes)
    // ACTIVIDAD: cada equipo tiene un entrenador (uno a uno)
    @OneToOne
    @JoinColumn(name = "entrenador_id", unique = true)
    private Entrenador entrenador;
}
