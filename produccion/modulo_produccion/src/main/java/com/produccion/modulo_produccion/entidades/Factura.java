package com.produccion.modulo_produccion.entidades;

import java.util.ArrayList;
import java.util.List;

public class Factura {
    private String facturaId;
    private String fechaEmision;
    private Float subtotal;
    private Float iva;
    private Float total;
    private List<DetalleFactura> detalles = new ArrayList<>();

    public Factura() {}

    public String getFacturaId() { return facturaId; }
    public void setFacturaId(String facturaId) { this.facturaId = facturaId; }

    public String getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(String fechaEmision) { this.fechaEmision = fechaEmision; }

    public Float getSubtotal() { return subtotal; }
    public void setSubtotal(Float subtotal) { this.subtotal = subtotal; }

    public Float getIva() { return iva; }
    public void setIva(Float iva) { this.iva = iva; }

    public Float getTotal() { return total; }
    public void setTotal(Float total) { this.total = total; }

    public List<DetalleFactura> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleFactura> detalles) { this.detalles = detalles; }
}
