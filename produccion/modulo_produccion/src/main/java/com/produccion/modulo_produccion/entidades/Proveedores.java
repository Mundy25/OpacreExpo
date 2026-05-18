package com.produccion.modulo_produccion.entidades;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Colección: proveedores
 * Esquema alineado al modelo no-relacional del PDF.
 */
@Document(collection = "proveedores")
public class Proveedores {

    @Id
    private String id;

    private String proveedorId;
    private String nombre;
    private String telefono;
    private String correo;
    private String direccion;

    public Proveedores() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProveedorId() { return proveedorId; }
    public void setProveedorId(String proveedorId) { this.proveedorId = proveedorId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}
