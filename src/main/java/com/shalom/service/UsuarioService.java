package com.shalom.service;

import java.util.List;
import com.shalom.entity.Usuario;

public interface UsuarioService {

    List<Usuario> listarTodos();
    
    Usuario obtenerPorId(int id);
    
    Usuario registrar(Usuario usuario);
    
    Usuario actualizar(Usuario usuario);
    
    void eliminar(int id);
    
    Usuario buscarPorUsernameYPassword(String username, String password);
}