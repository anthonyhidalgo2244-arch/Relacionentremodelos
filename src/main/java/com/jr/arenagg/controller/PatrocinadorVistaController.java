package com.jr.arenagg.controller;

import com.jr.arenagg.model.Patrocinador;
import com.jr.arenagg.service.PatrocinadorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patrocinadores")
public class PatrocinadorVistaController {

    private PatrocinadorService patrocinadorService;

    public PatrocinadorVistaController(PatrocinadorService patrocinadorService){
        this.patrocinadorService = patrocinadorService;
    }

    //LISTA
    @GetMapping
    public String lista(Model model){
        model.addAttribute("patrocinadores", patrocinadorService.traerTodos());
        return "patrocinadores/lista";
    }

    //FORMULARIO VACÍO
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("patrocinador", new Patrocinador());
        return "patrocinadores/formulario";
    }

    //FORMULARIO CON DATOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        return patrocinadorService.traerUno(id)
                .map(patrocinador -> {
                    model.addAttribute("patrocinador", patrocinador);
                    return "patrocinadores/formulario";
                })
                .orElse("redirect:/patrocinadores");
    }

    //GUARDAR (crear o actualizar)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Patrocinador patrocinador){
        patrocinadorService.guardar(patrocinador);
        return "redirect:/patrocinadores";
    }

    //ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        patrocinadorService.eliminar(id);
        return "redirect:/patrocinadores";
    }
}
