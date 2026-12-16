package com.jr.arenagg.controller;

import com.jr.arenagg.model.Equipo;
import com.jr.arenagg.model.Entrenador;
import com.jr.arenagg.service.EquipoService;
import com.jr.arenagg.service.EntrenadorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/equipos")
public class EquipoVistaController {

    private EquipoService equipoService;
    private EntrenadorService entrenadorService;

    public EquipoVistaController(EquipoService equipoService, EntrenadorService entrenadorService){
        this.equipoService = equipoService;
        this.entrenadorService = entrenadorService;
    }

    //LISTA
    @GetMapping
    public String lista(Model model){
        model.addAttribute("equipos", equipoService.traerTodos());
        return "equipos/lista";
    }

    //FORMULARIO VACÍO
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        return prepararFormulario(new Equipo(), model);
    }

    //FORMULARIO CON DATOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        return equipoService.traerUno(id)
                .map(equipo -> {
                    return prepararFormulario(equipo, model);
                })
                .orElse("redirect:/equipos");
    }

    //GUARDAR (crear o actualizar)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Equipo equipo,
                          @RequestParam(name = "entrenadorId", required = false) Integer entrenadorId,
                          Model model){
        if (entrenadorId == null) {
            model.addAttribute("error", "Selecciona un entrenador para el equipo.");
            return prepararFormulario(equipo, model);
        }
        Entrenador entrenador = entrenadorService.traerUno(entrenadorId).orElse(null);
        if (entrenador == null) {
            model.addAttribute("error", "El entrenador seleccionado ya no existe.");
            return prepararFormulario(equipo, model);
        }

        final int idEquipoActual = equipo.getId();
        boolean yaAsignado = equipoService.traerTodos().stream()
                .anyMatch(otro -> otro.getId() != idEquipoActual
                        && otro.getEntrenador() != null
                        && otro.getEntrenador().getId() == entrenadorId);
        if (yaAsignado) {
            equipo.setEntrenador(entrenador);
            model.addAttribute("error", "Ese entrenador ya está asignado a otro equipo.");
            return prepararFormulario(equipo, model);
        }
        equipo.setEntrenador(entrenador);
        equipoService.guardar(equipo);
        return "redirect:/equipos";
    }

    private String prepararFormulario(Equipo equipo, Model model){
        model.addAttribute("equipo", equipo);
        model.addAttribute("entrenadores", entrenadorService.traerTodos());
        return "equipos/formulario";
    }

    //ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        equipoService.eliminar(id);
        return "redirect:/equipos";
    }
}
