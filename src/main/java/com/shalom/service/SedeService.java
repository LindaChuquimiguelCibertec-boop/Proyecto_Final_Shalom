package com.shalom.service;

import java.util.List;
import com.shalom.entity.Sede;

public interface SedeService {
    
    List<Sede> listarTodas();
    
    List<Sede> buscarPorNombre(String nombre);
    
    Sede obtenerPorId(int id);
    
    Sede registrar(Sede sede);
    
    Sede actualizar(Sede sede);
    
    void eliminar(int id);
    
    double calcularCostoEnvio(int idOrigen, int idDestino, double peso);
}