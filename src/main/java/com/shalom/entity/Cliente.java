package com.shalom.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_clientes") // Verifica si tu tabla se llama así o cambia el nombre
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private int idCliente;

    @Column(name = "dni_emisor")
    private String dniEmisor;

    @Column(name = "nombre_emisor")
    private String nombreEmisor;

    @Column(name = "dni_receptor")
    private String dniReceptor;

    @Column(name = "nombre_receptor")
    private String nombreReceptor;

    @Column(name = "telefono_receptor")
    private String telefonoReceptor;

    public Cliente() {}

   
    public int getId_cliente() { return idCliente; }
    public void setId_cliente(int id_cliente) { this.idCliente = id_cliente; }
    
    public String getDni_emisor() { return dniEmisor; }
    public void setDni_emisor(String dni_emisor) { this.dniEmisor = dni_emisor; }
    
    public String getNombre_emisor() { return nombreEmisor; }
    public void setNombre_emisor(String nombre_emisor) { this.nombreEmisor = nombre_emisor; }
    
    public String getDni_receptor() { return dniReceptor; }
    public void setDni_receptor(String dni_receptor) { this.dniReceptor = dni_receptor; }
    
    public String getNombre_receptor() { return nombreReceptor; }
    public void setNombre_receptor(String nombre_receptor) { this.nombreReceptor = nombre_receptor; }
    
    public String getTelefono_receptor() { return telefonoReceptor; }
    public void setTelefono_receptor(String telefono_receptor) { this.telefonoReceptor = telefono_receptor; }

 
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public String getDniEmisor() { return dniEmisor; }
    public void setDniEmisor(String dniEmisor) { this.dniEmisor = dniEmisor; }
    public String getNombreEmisor() { return nombreEmisor; }
    public void setNombreEmisor(String nombreEmisor) { this.nombreEmisor = nombreEmisor; }
    public String getDniReceptor() { return dniReceptor; }
    public void setDniReceptor(String dniReceptor) { this.dniReceptor = dniReceptor; }
    public String getNombreReceptor() { return nombreReceptor; }
    public void setNombreReceptor(String nombreReceptor) { this.nombreReceptor = nombreReceptor; }
    public String getTelefonoReceptor() { return telefonoReceptor; }
    public void setTelefonoReceptor(String telefono_receptor) { this.telefonoReceptor = telefono_receptor; }
}