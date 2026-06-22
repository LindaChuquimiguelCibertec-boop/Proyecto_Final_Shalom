package com.shalom.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "tb_pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private int id_pedido;

    @Column(name = "codigo_tracking")
    private String codigo_tracking;

    @Column(name = "peso")
    private double peso;

    @Column(name = "costo")
    private double costo;

    @Column(name = "estado")
    private String estado;

    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private Timestamp fecha_registro;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_origen")  
    private Sede origen;

    @ManyToOne
    @JoinColumn(name = "id_destino")  
    private Sede destino;

    public Pedido() {
        this.cliente = new Cliente();
        this.origen = new Sede();
        this.destino = new Sede();
    }

    public int getId_pedido() { return id_pedido; }
    public void setId_pedido(int id_pedido) { this.id_pedido = id_pedido; }

    public String getCodigo_tracking() { return codigo_tracking; }
    public void setCodigo_tracking(String codigo_tracking) { this.codigo_tracking = codigo_tracking; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Sede getOrigen() { return origen; }
    public void setOrigen(Sede origen) { this.origen = origen; }

    public Sede getDestino() { return destino; }
    public void setDestino(Sede destino) { this.destino = destino; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Timestamp getFecha_registro() { return fecha_registro; }
    public void setFecha_registro(Timestamp fecha_registro) { this.fecha_registro = fecha_registro; }
}