package com.produccion.modulo_produccion.entidades;

/** Subdocumento embebido en Compras para snapshot del proveedor */
public class ProveedorResumen {
    private String proveedorId;
    private String nombre;

    public ProveedorResumen() {}

    public String getProveedorId() { return proveedorId; }
    public void setProveedorId(String proveedorId) { this.proveedorId = proveedorId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
