package com.jr.arenagg.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class PerfilGamer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nickname;
    private String rango;
    private String plataforma;

    // PASO 3: la relación con Jugador se escribe en la clase Jugador
}
