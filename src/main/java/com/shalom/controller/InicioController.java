package com.shalom.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class InicioController {

    @GetMapping("/inicio")
    public String inicio() {
        return "Inicio/Inicio"; 
    }

    @GetMapping("/mantenimiento")
    public String mantenimiento(HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/"; 
        }
        return "Inicio/Mantenimiento"; 
    }
}