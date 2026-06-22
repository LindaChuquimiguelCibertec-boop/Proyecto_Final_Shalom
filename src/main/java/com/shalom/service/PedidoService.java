package com.shalom.service;

import java.util.List;
import com.shalom.entity.Pedido;

public interface PedidoService {

    List<Pedido> listarTodos();
    
    List<Pedido> buscarPorTexto(String texto);
    
    Pedido obtenerPorId(int id);
    
    Pedido registrarEnvio(Pedido pedido);
    
    Pedido actualizarEnvio(Pedido pedido);
    
    void eliminarEnvio(int id);
}