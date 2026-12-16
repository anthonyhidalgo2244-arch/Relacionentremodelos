package com.jr.arenagg.controller;

import com.jr.arenagg.model.PerfilGamer;
import com.jr.arenagg.service.PerfilGamerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/perfiles")
public class PerfilGamerVistaController {

    private PerfilGamerService perfilGamerService;

    public PerfilGamerVistaController(PerfilGamerService perfilGamerService){
        this.perfilGamerService = perfilGamerService;
    }

    //LISTA
    @GetMapping
    public String lista(Model model){
        model.addAttribute("perfiles", perfilGamerService.traerTodos());
        return "perfiles/lista";
    }

    //FORMULARIO VACÍO
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("perfilGamer", new PerfilGamer());
        return "perfiles/formulario";
    }

    //FORMULARIO CON DATOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        return perfilGamerService.traerUno(id)
                .map(perfilGamer -> {
                    model.addAttribute("perfilGamer", perfilGamer);
                    return "perfiles/formulario";
                })
                .orElse("redirect:/perfiles");
    }

    //GUARDAR (crear o actualizar)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute PerfilGamer perfilGamer){
        perfilGamerService.guardar(perfilGamer);
        return "redirect:/perfiles";
    }

    //ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        perfilGamerService.eliminar(id);
        return "redirect:/perfiles";
    }
}
