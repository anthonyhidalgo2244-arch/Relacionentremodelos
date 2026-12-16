package com.jr.arenagg.service;

import com.jr.arenagg.model.Videojuego;
import com.jr.arenagg.repository.VideojuegoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VideojuegoService {

    private VideojuegoRepository videojuegoRepository;

    public VideojuegoService(VideojuegoRepository videojuegoRepository){
        this.videojuegoRepository = videojuegoRepository;
    }

    //TRAER TODOS
    public List <Videojuego> traerTodos(){
        return videojuegoRepository.findAll();
    }

    //TRAER UNO
    public Optional <Videojuego> traerUno(int id){
        return videojuegoRepository.findById(id);
    }

    //GUARDAR
    public Videojuego guardar(Videojuego videojuego){
        return videojuegoRepository.save(videojuego);
    }

    //ELIMINAR
    public boolean eliminar (int id){
        if ( videojuegoRepository.existsById(id)){
            videojuegoRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}
