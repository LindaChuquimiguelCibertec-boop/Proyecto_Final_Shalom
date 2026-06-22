package com.shalom.service;

import java.util.List;
import com.shalom.entity.Cliente;

public interface ClienteService {

    List<Cliente> listarTodos();
    
    Cliente obtenerPorId(int id);
    
    Cliente registrar(Cliente cliente);
}