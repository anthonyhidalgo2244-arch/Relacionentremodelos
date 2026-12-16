package com.jr.arenagg.service;

import com.jr.arenagg.model.Torneo;
import com.jr.arenagg.repository.TorneoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TorneoService {

    private TorneoRepository torneoRepository;

    public TorneoService(TorneoRepository torneoRepository){
        this.torneoRepository = torneoRepository;
    }

    //TRAER TODOS
    public List <Torneo> traerTodos(){
        return torneoRepository.findAll();
    }

    //TRAER UNO
    public Optional <Torneo> traerUno(int id){
        return torneoRepository.findById(id);
    }

    //GUARDAR
    public Torneo guardar(Torneo torneo){
        return torneoRepository.save(torneo);
    }

    //ELIMINAR
    public boolean eliminar (int id){
        if ( torneoRepository.existsById(id)){
            torneoRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}
