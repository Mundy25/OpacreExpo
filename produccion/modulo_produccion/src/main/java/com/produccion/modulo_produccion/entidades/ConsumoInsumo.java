package com.produccion.modulo_produccion.entidades;

/**
 * Subdocumento embebido dentro de OrdenProduccion.
 * Reemplaza la colección TrazabilidadProduccion separada.
 * Registra el consumo real de cada insumo durante la producción.
 */
public class ConsumoInsumo {

    private String insumoId;
    private Long cantidadUsada;
    private String fechaConsumo;

    public ConsumoInsumo() {}

    public String getInsumoId() { return insumoId; }
    public void setInsumoId(String insumoId) { this.insumoId = insumoId; }

    public Long getCantidadUsada() { return cantidadUsada; }
    public void setCantidadUsada(Long cantidadUsada) { this.cantidadUsada = cantidadUsada; }

    public String getFechaConsumo() { return fechaConsumo; }
    public void setFechaConsumo(String fechaConsumo) { this.fechaConsumo = fechaConsumo; }
}
