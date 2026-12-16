package com.jr.arenagg.controller;

import com.jr.arenagg.model.Videojuego;
import com.jr.arenagg.service.VideojuegoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/videojuegos")
public class VideojuegoVistaController {

    private VideojuegoService videojuegoService;

    public VideojuegoVistaController(VideojuegoService videojuegoService){
        this.videojuegoService = videojuegoService;
    }

    //LISTA
    @GetMapping
    public String lista(Model model){
        model.addAttribute("videojuegos", videojuegoService.traerTodos());
        return "videojuegos/lista";
    }

    //FORMULARIO VACÍO
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("videojuego", new Videojuego());
        return "videojuegos/formulario";
    }

    //FORMULARIO CON DATOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        return videojuegoService.traerUno(id)
                .map(videojuego -> {
                    model.addAttribute("videojuego", videojuego);
                    return "videojuegos/formulario";
                })
                .orElse("redirect:/videojuegos");
    }

    //GUARDAR (crear o actualizar)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Videojuego videojuego){
        videojuegoService.guardar(videojuego);
        return "redirect:/videojuegos";
    }

    //ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        videojuegoService.eliminar(id);
        return "redirect:/videojuegos";
    }
}
