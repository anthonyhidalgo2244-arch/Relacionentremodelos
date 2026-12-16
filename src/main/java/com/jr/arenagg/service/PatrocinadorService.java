package com.jr.arenagg.service;

import com.jr.arenagg.model.Patrocinador;
import com.jr.arenagg.repository.PatrocinadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatrocinadorService {

    private PatrocinadorRepository patrocinadorRepository;

    public PatrocinadorService(PatrocinadorRepository patrocinadorRepository){
        this.patrocinadorRepository = patrocinadorRepository;
    }

    //TRAER TODOS
    public List <Patrocinador> traerTodos(){
        return patrocinadorRepository.findAll();
    }

    //TRAER UNO
    public Optional <Patrocinador> traerUno(int id){
        return patrocinadorRepository.findById(id);
    }

    //GUARDAR
    public Patrocinador guardar(Patrocinador patrocinador){
        return patrocinadorRepository.save(patrocinador);
    }

    //ELIMINAR
    public boolean eliminar (int id){
        if ( patrocinadorRepository.existsById(id)){
            patrocinadorRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}
