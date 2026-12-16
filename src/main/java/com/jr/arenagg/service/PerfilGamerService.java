package com.jr.arenagg.service;

import com.jr.arenagg.model.PerfilGamer;
import com.jr.arenagg.repository.PerfilGamerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilGamerService {

    private PerfilGamerRepository perfilGamerRepository;

    public PerfilGamerService(PerfilGamerRepository perfilGamerRepository){
        this.perfilGamerRepository = perfilGamerRepository;
    }

    //TRAER TODOS
    public List <PerfilGamer> traerTodos(){
        return perfilGamerRepository.findAll();
    }

    //TRAER UNO
    public Optional <PerfilGamer> traerUno(int id){
        return perfilGamerRepository.findById(id);
    }

    //GUARDAR
    public PerfilGamer guardar(PerfilGamer perfilGamer){
        return perfilGamerRepository.save(perfilGamer);
    }

    //ELIMINAR
    public boolean eliminar (int id){
        if ( perfilGamerRepository.existsById(id)){
            perfilGamerRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}
