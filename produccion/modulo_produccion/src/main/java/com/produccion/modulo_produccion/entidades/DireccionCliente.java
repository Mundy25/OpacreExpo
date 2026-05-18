package com.produccion.modulo_produccion.entidades;

/**
 * Subdocumento embebido dentro de Clientes.
 * Representa una dirección de entrega del cliente.
 */
public class DireccionCliente {

    private String etiqueta;
    private String direccion;
    private String ciudad;
    private String tipo;

    public DireccionCliente() {}

    public String getEtiqueta() { return etiqueta; }
    public void setEtiqueta(String etiqueta) { this.etiqueta = etiqueta; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
