package com.shalom.service;

import java.sql.Timestamp;
import java.util.List;
import java.util.Random;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shalom.entity.Pedido;
import com.shalom.entity.Cliente;
import com.shalom.repository.PedidoRepository;
import com.shalom.repository.ClienteRepository;

@Service
public class PedidoServiceImpl implements PedidoService {

    @Autowired
    private PedidoRepository repoPedido;

    @Autowired
    private ClienteRepository repoCliente;

    @Autowired
    private SedeService sedeService;

    @Override
    public List<Pedido> listarTodos() {
        return repoPedido.findAll();
    }

    @Override
    public List<Pedido> buscarPorTexto(String texto) {
        return repoPedido.findAll().stream()
                .filter(p -> (p.getCodigo_tracking() != null && p.getCodigo_tracking().toLowerCase().contains(texto.toLowerCase())) ||
                             (p.getCliente() != null && p.getCliente().getNombre_emisor() != null && p.getCliente().getNombre_emisor().toLowerCase().contains(texto.toLowerCase())) ||
                             (p.getCliente() != null && p.getCliente().getNombre_receptor() != null && p.getCliente().getNombre_receptor().toLowerCase().contains(texto.toLowerCase())))
                .toList();
    }

    @Override
    public Pedido obtenerPorId(int id) {
        return repoPedido.findById(id).orElse(null);
    }

    @Override
    public Pedido registrarEnvio(Pedido pedido) {
   
        Cliente clienteGuardado = repoCliente.save(pedido.getCliente());
        pedido.setCliente(clienteGuardado);

 
        String tracking = "SHA" + (100 + new Random().nextInt(900)); 
        pedido.setCodigo_tracking(tracking);
 
        double costo = sedeService.calcularCostoEnvio(
                pedido.getOrigen().getIdSede(), 
                pedido.getDestino().getIdSede(), 
                pedido.getPeso()
        );
        pedido.setCosto(costo);

 
        pedido.setEstado("Pendiente");
        pedido.setFecha_registro(new Timestamp(System.currentTimeMillis()));

        return repoPedido.save(pedido);
    }

    @Override
    public Pedido actualizarEnvio(Pedido pedido) {
        Pedido existente = obtenerPorId(pedido.getId_pedido());
        if (existente != null) {
            pedido.getCliente().setId_cliente(existente.getCliente().getId_cliente());
            repoCliente.save(pedido.getCliente());

            pedido.setCodigo_tracking(existente.getCodigo_tracking());
            pedido.setFecha_registro(existente.getFecha_registro());
            
   
            double costo = sedeService.calcularCostoEnvio(
                    pedido.getOrigen().getIdSede(), 
                    pedido.getDestino().getIdSede(), 
                    pedido.getPeso()
            );
            pedido.setCosto(costo);
        }
        return repoPedido.save(pedido);
    }

    @Override
    public void eliminarEnvio(int id) {
        repoPedido.deleteById(id);
    }
}