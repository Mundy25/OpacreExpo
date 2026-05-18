package com.produccion.modulo_produccion.entidades;

public class DetalleFactura {
    private String productoId;
    private int cantidad;
    private Float precioUnitario;

    public DetalleFactura() {}

    public String getProductoId() { return productoId; }
    public void setProductoId(String productoId) { this.productoId = productoId; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public Float getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(Float precioUnitario) { this.precioUnitario = precioUnitario; }
}
