package mongo_backend.demo.models;

import java.time.LocalDate;
import java.util.List;

public class Factura {
    private String facturaId;
    private LocalDate fechaEmisión;
    private Double subtotal;
    private Double iva;
    private Double total;
    private List<DetalleFactura> detalles;

    public String getFacturaId() {
        return facturaId;
    }

    public void setFacturaId(String facturaId) {
        this.facturaId = facturaId;
    }

    public LocalDate getFechaEmisión() {
        return fechaEmisión;
    }

    public void setFechaEmisión(LocalDate fechaEmisión) {
        this.fechaEmisión = fechaEmisión;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getIva() {
        return iva;
    }

    public void setIva(Double iva) {
        this.iva = iva;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public List<DetalleFactura> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleFactura> detalles) {
        this.detalles = detalles;
    }
}
