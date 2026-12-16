package com.jr.arenagg.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Patrocinador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private double aporte;

    // ACTIVIDAD: un patrocinador apoya a muchos equipos y un equipo tiene muchos patrocinadores
}
