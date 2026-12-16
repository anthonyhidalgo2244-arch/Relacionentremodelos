package com.jr.arenagg.service;

import com.jr.arenagg.model.Jugador;
import com.jr.arenagg.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    private JugadorRepository jugadorRepository;

    public JugadorService(JugadorRepository jugadorRepository){
        this.jugadorRepository = jugadorRepository;
    }

    //TRAER TODOS
    public List <Jugador> traerTodos(){
        return jugadorRepository.findAll();
    }

    //TRAER UNO
    public Optional <Jugador> traerUno(int id){
        return jugadorRepository.findById(id);
    }

    //GUARDAR
    public Jugador guardar(Jugador jugador){
        return jugadorRepository.save(jugador);
    }

    //ELIMINAR
    public boolean eliminar (int id){
        if ( jugadorRepository.existsById(id)){
            jugadorRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}
