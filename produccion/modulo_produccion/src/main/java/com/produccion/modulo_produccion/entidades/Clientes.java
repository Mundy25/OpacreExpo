package com.produccion.modulo_produccion.entidades;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Colección: clientes
 * Las direcciones del cliente se almacenan como array embebido.
 */
@Document(collection = "clientes")
public class Clientes {

    @Id
    private String id;

    private String clienteId;
    private String nombre;

    @Indexed(unique = true)
    private String identificacion;

    @Indexed(unique = true)
    private String email;

    private String password;
    private String telefono;
    private String fechaRegistro;

    /** Direcciones embebidas: evita colección separada de direcciones_cliente */
    private List<DireccionCliente> direcciones = new ArrayList<>();

    public Clientes() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getClienteId() { return clienteId; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public List<DireccionCliente> getDirecciones() { return direcciones; }
    public void setDirecciones(List<DireccionCliente> direcciones) { this.direcciones = direcciones; }
}
