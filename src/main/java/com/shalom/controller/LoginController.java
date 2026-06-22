package com.shalom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;
import com.shalom.repository.UsuarioRepository;
import com.shalom.entity.Usuario;

@Controller
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/")
    public String index() {
        return "login/login"; 
    }

    @PostMapping("/login")
    public String autenticar(@RequestParam String username, @RequestParam String password, HttpSession session) {
 
        Usuario usuario = usuarioRepository.findByUsernameAndPassword(username, password);
        
        if (usuario != null) {
 
            session.setAttribute("usuarioLogueado", usuario);
            return "redirect:/mantenimiento"; 
        }
        
 
        return "login/login"; 
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();  
        return "redirect:/";  
    }
}