package com.shalom.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import com.shalom.entity.Pedido;
import com.shalom.entity.Sede;
import com.shalom.service.PedidoService;
import com.shalom.service.SedeService;

@Controller
@RequestMapping("/pedido")
public class PedidoController {

    @Autowired private PedidoService pedidoService;
    @Autowired private SedeService sedeService;

    @GetMapping("/lista")
    public String listarPedidos(HttpSession session, Model model) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        model.addAttribute("listaPedidos", pedidoService.listarTodos());
        model.addAttribute("sedes", sedeService.listarTodas());
        model.addAttribute("pedido", new Pedido()); 
        return "Pedido/ListadoPedido"; 
    }

    @GetMapping("/nuevo")
    public String prepararNuevo(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("sedes", sedeService.listarTodas());
        return "Pedido/RegistroPedido"; 
    }

    @PostMapping("/registrar")
    public String registrarPedido(@ModelAttribute("pedido") Pedido pedido, Model model) {
        try {
            pedidoService.registrarEnvio(pedido);
            model.addAttribute("mensaje", "¡ENVÍO REGISTRADO CON ÉXITO!");
            model.addAttribute("tipo", "success");
            model.addAttribute("registroCompletado", true);
        } catch (Exception e) {
            model.addAttribute("mensaje", "Error al registrar el envío");
            model.addAttribute("tipo", "danger");
        }
        model.addAttribute("sedes", sedeService.listarTodas());
        return "Pedido/RegistroPedido";
    }

 
    @PostMapping("/actualizar")
    public String actualizarPedido(HttpSession session, @ModelAttribute("pedido") Pedido p, RedirectAttributes ra) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        pedidoService.actualizarEnvio(p);
        return "redirect:/pedido/lista";
    }

    @GetMapping("/eliminar")
    public String eliminarPedido(HttpSession session, @RequestParam("id") int id) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        pedidoService.eliminarEnvio(id);
        return "redirect:/pedido/lista";
    }

    @GetMapping("/buscar")
    public String buscarPedidos(HttpSession session, @RequestParam("txtBuscar") String t, Model m) {
        if (session.getAttribute("usuarioLogueado") == null) return "redirect:/";
        m.addAttribute("listaPedidos", pedidoService.buscarPorTexto(t));
        return "Pedido/ListadoPedido"; 
    }

    @GetMapping("/buscarPorId")
    @ResponseBody
    public Pedido buscarPedidoPorId(@RequestParam("id") int id) { return pedidoService.obtenerPorId(id); }

    @GetMapping("/reporte")
    public void generarReportePdf(jakarta.servlet.http.HttpServletResponse response) throws java.io.IOException {
        com.shalom.util.Generador.crearReporteGeneral(pedidoService.listarTodos(), response.getOutputStream());
    }
}