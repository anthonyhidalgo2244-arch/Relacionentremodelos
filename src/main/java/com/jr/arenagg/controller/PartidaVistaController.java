package com.jr.arenagg.controller;

import com.jr.arenagg.model.Partida;
import com.jr.arenagg.model.Torneo;
import com.jr.arenagg.model.Equipo;
import com.jr.arenagg.service.PartidaService;
import com.jr.arenagg.service.TorneoService;
import com.jr.arenagg.service.EquipoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/partidas")
public class PartidaVistaController {

    private PartidaService partidaService;
    private TorneoService torneoService;
    private EquipoService equipoService;

    public PartidaVistaController(PartidaService partidaService, TorneoService torneoService, EquipoService equipoService){
        this.partidaService = partidaService;
        this.torneoService = torneoService;
        this.equipoService = equipoService;
    }

    //LISTA
    @GetMapping
    public String lista(Model model){
        model.addAttribute("partidas", partidaService.traerTodos());
        return "partidas/lista";
    }

    //FORMULARIO VACÍO
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        return prepararFormulario(new Partida(), model);
    }

    //FORMULARIO CON DATOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        return partidaService.traerUno(id)
                .map(partida -> {
                    return prepararFormulario(partida, model);
                })
                .orElse("redirect:/partidas");
    }

    //GUARDAR (crear o actualizar)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Partida partida,
                          @RequestParam(name = "torneoId", required = false) Integer torneoId,
                          @RequestParam(name = "equipoLocalId", required = false) Integer equipoLocalId,
                          @RequestParam(name = "equipoVisitanteId", required = false) Integer equipoVisitanteId,
                          Model model){
        Torneo torneo = torneoId == null ? null : torneoService.traerUno(torneoId).orElse(null);
        Equipo local = equipoLocalId == null ? null : equipoService.traerUno(equipoLocalId).orElse(null);
        Equipo visitante = equipoVisitanteId == null ? null : equipoService.traerUno(equipoVisitanteId).orElse(null);
        if (torneo == null || local == null || visitante == null) {
            partida.setTorneo(torneo);
            partida.setEquipoLocal(local);
            partida.setEquipoVisitante(visitante);
            model.addAttribute("error", "Selecciona un torneo, un equipo local y un equipo visitante válidos.");
            return prepararFormulario(partida, model);
        }
        partida.setTorneo(torneo);
        partida.setEquipoLocal(local);
        partida.setEquipoVisitante(visitante);
        partidaService.guardar(partida);
        return "redirect:/partidas";
    }

    private String prepararFormulario(Partida partida, Model model){
        model.addAttribute("partida", partida);
        model.addAttribute("torneos", torneoService.traerTodos());
        model.addAttribute("equipos", equipoService.traerTodos());
        return "partidas/formulario";
    }

    //ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        partidaService.eliminar(id);
        return "redirect:/partidas";
    }
}
