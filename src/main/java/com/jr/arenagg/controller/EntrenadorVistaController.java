package com.jr.arenagg.controller;

import com.jr.arenagg.model.Entrenador;
import com.jr.arenagg.service.EntrenadorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/entrenadores")
public class EntrenadorVistaController {

    private EntrenadorService entrenadorService;

    public EntrenadorVistaController(EntrenadorService entrenadorService){
        this.entrenadorService = entrenadorService;
    }

    //LISTA
    @GetMapping
    public String lista(Model model){
        model.addAttribute("entrenadores", entrenadorService.traerTodos());
        return "entrenadores/lista";
    }

    //FORMULARIO VACÍO
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("entrenador", new Entrenador());
        return "entrenadores/formulario";
    }

    //FORMULARIO CON DATOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        return entrenadorService.traerUno(id)
                .map(entrenador -> {
                    model.addAttribute("entrenador", entrenador);
                    return "entrenadores/formulario";
                })
                .orElse("redirect:/entrenadores");
    }

    //GUARDAR (crear o actualizar)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Entrenador entrenador){
        entrenadorService.guardar(entrenador);
        return "redirect:/entrenadores";
    }

    //ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        entrenadorService.eliminar(id);
        return "redirect:/entrenadores";
    }
}
