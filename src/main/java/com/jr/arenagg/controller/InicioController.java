package com.jr.arenagg.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    //PÁGINA DE INICIO
    @GetMapping("/")
    public String inicio(){
        return "index";
    }
}
