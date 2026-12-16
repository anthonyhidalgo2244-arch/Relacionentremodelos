package com.jr.arenagg.service;

import com.jr.arenagg.model.Entrenador;
import com.jr.arenagg.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EntrenadorService {

    private EntrenadorRepository entrenadorRepository;

    public EntrenadorService(EntrenadorRepository entrenadorRepository){
        this.entrenadorRepository = entrenadorRepository;
    }

    //TRAER TODOS
    public List <Entrenador> traerTodos(){
        return entrenadorRepository.findAll();
    }

    //TRAER UNO
    public Optional <Entrenador> traerUno(int id){
        return entrenadorRepository.findById(id);
    }

    //GUARDAR
    public Entrenador guardar(Entrenador entrenador){
        return entrenadorRepository.save(entrenador);
    }

    //ELIMINAR
    public boolean eliminar (int id){
        if ( entrenadorRepository.existsById(id)){
            entrenadorRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}
