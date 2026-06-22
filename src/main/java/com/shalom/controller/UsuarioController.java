package com.shalom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import com.shalom.entity.Usuario;
import com.shalom.service.UsuarioService;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired private UsuarioService usuarioService;

    @GetMapping("/lista")
    public String listarUsuarios(HttpSession session, Model model) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "Usuario/ListadoUsuario"; 
    }

    @GetMapping("/nuevo")
    public String prepararNuevo(HttpSession session, Model model) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        model.addAttribute("usuario", new Usuario());
        return "Usuario/RegistroUsuario"; 
    }

    @PostMapping("/registrar")
    public String registrarUsuario(HttpSession session, @ModelAttribute("usuario") Usuario u, RedirectAttributes ra) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        usuarioService.registrar(u);
        return "redirect:/usuario/lista";
    }

    @PostMapping("/actualizar")
    public String actualizarUsuario(HttpSession session, @ModelAttribute("usuario") Usuario u, RedirectAttributes ra) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        usuarioService.actualizar(u);
        return "redirect:/usuario/lista";
    }

    @GetMapping("/eliminar")
    public String eliminarUsuario(HttpSession session, @RequestParam("id") int id) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        usuarioService.eliminar(id);
        return "redirect:/usuario/lista";
    }

    @GetMapping("/buscarPorId")
    @ResponseBody
    public Usuario buscarUsuarioPorId(@RequestParam("id") int id) { return usuarioService.obtenerPorId(id); }
}