package com.shalom.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shalom.entity.Cliente;
import com.shalom.repository.ClienteRepository;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository repoCliente;

    @Override
    public List<Cliente> listarTodos() {
        return repoCliente.findAll();
    }

    @Override
    public Cliente obtenerPorId(int id) {
        return repoCliente.findById(id).orElse(null);
    }

    @Override
    public Cliente registrar(Cliente cliente) {
        return repoCliente.save(cliente);
    }
}