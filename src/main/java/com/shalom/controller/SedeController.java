package com.shalom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import com.shalom.entity.Sede;
import com.shalom.service.SedeService;

@Controller
@RequestMapping("/sede")
public class SedeController {

    @Autowired private SedeService sedeService;

    @GetMapping("/lista")
    public String listarSedes(HttpSession session, Model model) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        model.addAttribute("listaSedes", sedeService.listarTodas());
        return "Sede/ListadoSede";
    }

    @GetMapping("/nuevo")
    public String prepararNuevo(HttpSession session, Model model) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        model.addAttribute("sede", new Sede());
        return "Sede/RegistroSede";
    }

    @PostMapping("/registrar")
    public String registrarSede(HttpSession session, @ModelAttribute("sede") Sede s, RedirectAttributes ra) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        sedeService.registrar(s);
        return "redirect:/sede/lista";
    }

    @PostMapping("/actualizar")
    public String actualizarSede(HttpSession session, @ModelAttribute("sede") Sede s, RedirectAttributes ra) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        sedeService.actualizar(s);
        return "redirect:/sede/lista";
    }

    @GetMapping("/eliminar")
    public String eliminarSede(HttpSession session, @RequestParam("id") int id) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        sedeService.eliminar(id);
        return "redirect:/sede/lista";
    }
    
    @GetMapping("/buscar")
    public String buscarSede(HttpSession session, @RequestParam("txtBuscar") String n, Model m) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        m.addAttribute("listaSedes", sedeService.buscarPorNombre(n));
        return "Sede/ListadoSede";
    }
    
    @GetMapping("/buscarPorId")
    @ResponseBody
    public Sede buscarSedePorId(@RequestParam("id") int id) { return sedeService.obtenerPorId(id); }

    @GetMapping("/calculadora")
    public String abrirCalculadora(Model m) {
        m.addAttribute("sedes", sedeService.listarTodas());
        return "Sede/Calculadora";
    }
    
    @PostMapping("/calculadora/calcular")
    public String calcularCosto(@RequestParam("idOrigen") int idO, @RequestParam("idDestino") int idD, @RequestParam("peso") double p, Model m) {
        m.addAttribute("costoFinal", String.format("%.2f", sedeService.calcularCostoEnvio(idO, idD, p)));
        m.addAttribute("sedes", sedeService.listarTodas());
        return "Sede/Calculadora";
    }
}