package com.produccion.modulo_produccion.entidades;

/**
 * Detalle de una compra.
 * - insumoId: se usa cuando se compran insumos para fabricación (chalecos).
 * - productoId: se usa cuando se compran productos terminados a proveedor (otros productos).
 * Solo uno de los dos debe estar presente en cada detalle.
 */
public class DetalleCompra {

    private String insumoId;
    private String productoId;
    private Long cantidad;
    private Float precioUnitario;
    private Float subTotal;

    public DetalleCompra() {}

    public String getInsumoId() { return insumoId; }
    public void setInsumoId(String insumoId) { this.insumoId = insumoId; }

    public String getProductoId() { return productoId; }
    public void setProductoId(String productoId) { this.productoId = productoId; }

    public Long getCantidad() { return cantidad; }
    public void setCantidad(Long cantidad) { this.cantidad = cantidad; }

    public Float getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(Float precioUnitario) { this.precioUnitario = precioUnitario; }

    public Float getSubTotal() { return subTotal; }
    public void setSubTotal(Float subTotal) { this.subTotal = subTotal; }
}
