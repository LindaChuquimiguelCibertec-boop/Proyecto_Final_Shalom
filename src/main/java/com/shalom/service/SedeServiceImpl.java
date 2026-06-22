package com.shalom.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shalom.entity.Sede;
import com.shalom.repository.SedeRepository;

@Service
public class SedeServiceImpl implements SedeService {

    @Autowired
    private SedeRepository repoSede;

    @Override
    public List<Sede> listarTodas() {
        return repoSede.findAll();
    }

    @Override
    public List<Sede> buscarPorNombre(String nombre) {
 
        return repoSede.findAll().stream()
                .filter(s -> s.getNombreSede().toLowerCase().contains(nombre.toLowerCase()))
                .toList();
    }

    @Override
    public Sede obtenerPorId(int id) {
        return repoSede.findById(id).orElse(null);
    }

    @Override
    public Sede registrar(Sede sede) {
        return repoSede.save(sede);
    }

    @Override
    public Sede actualizar(Sede sede) {
        return repoSede.save(sede);  
    }

    @Override
    public void eliminar(int id) {
        repoSede.deleteById(id);
    }

    @Override
    public double calcularCostoEnvio(int idOrigen, int idDestino, double peso) {
        Sede origen = obtenerPorId(idOrigen);
        Sede destino = obtenerPorId(idDestino);

        double distanciaTotal = 0;
        if (origen != null && destino != null) {
            distanciaTotal = origen.getDistanciaKm() + destino.getDistanciaKm();
        }

        double tarifa = 0.01;        
        double costoMin = 10.0;     
        double costoMax = 30.0;      

        double costo = peso * distanciaTotal * tarifa;
        if (costo < costoMin) costo = costoMin;
        if (costo > costoMax) costo = costoMax;

        return costo;
    }
}