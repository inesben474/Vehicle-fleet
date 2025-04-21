package com.etap.gestion_parc_auto.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String accueil() {
        return "index"; // Va chercher index.html dans templates
    }
}
