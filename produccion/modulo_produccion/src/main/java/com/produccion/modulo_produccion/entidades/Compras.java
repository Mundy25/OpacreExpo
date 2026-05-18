package com.produccion.modulo_produccion.entidades;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Colección: compras
 * Nueva colección del modelo no-relacional (existía en el PDF, faltaba en el código).
 * El proveedor se embebe como snapshot. Los detalles de insumos van como array embebido.
 */
@Document(collection = "compras")
public class Compras {

    @Id
    private String id;

    private String compraId;
    private ProveedorResumen proveedor;
    private String usuarioId;
    private String fechaCompra;
    private String fechaEntrega;
    private String observaciones;
    private List<DetalleCompra> detalles = new ArrayList<>();

    public Compras() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCompraId() { return compraId; }
    public void setCompraId(String compraId) { this.compraId = compraId; }

    public ProveedorResumen getProveedor() { return proveedor; }
    public void setProveedor(ProveedorResumen proveedor) { this.proveedor = proveedor; }

    public String getUsuarioId() { return usuarioId; }
    public void setUsuarioId(String usuarioId) { this.usuarioId = usuarioId; }

    public String getFechaCompra() { return fechaCompra; }
    public void setFechaCompra(String fechaCompra) { this.fechaCompra = fechaCompra; }

    public String getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(String fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public List<DetalleCompra> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleCompra> detalles) { this.detalles = detalles; }
}
