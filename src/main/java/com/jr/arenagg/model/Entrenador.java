package com.jr.arenagg.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private int experiencia;

    // ACTIVIDAD: la relación con Equipo se escribe en la clase Equipo
}
