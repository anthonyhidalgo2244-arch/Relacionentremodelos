package com.jr.arenagg.service;

import com.jr.arenagg.model.Partida;
import com.jr.arenagg.repository.PartidaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PartidaService {

    private PartidaRepository partidaRepository;

    public PartidaService(PartidaRepository partidaRepository){
        this.partidaRepository = partidaRepository;
    }

    //TRAER TODOS
    public List <Partida> traerTodos(){
        return partidaRepository.findAll();
    }

    //TRAER UNO
    public Optional <Partida> traerUno(int id){
        return partidaRepository.findById(id);
    }

    //GUARDAR
    public Partida guardar(Partida partida){
        return partidaRepository.save(partida);
    }

    //ELIMINAR
    public boolean eliminar (int id){
        if ( partidaRepository.existsById(id)){
            partidaRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}
