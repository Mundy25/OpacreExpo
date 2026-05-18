package com.produccion.modulo_produccion.entidades;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Colección: productos
 * - esProduccionPropia: true = chaleco (se fabrica), false = comprado a proveedor
 * - stockMinimoReserva: unidades reservadas para canal presencial/telefónico
 * - receta: embebida, solo aplica si esProduccionPropia = true
 */
@Document(collection = "productos")
public class Productos {

    @Id
    private String id;

    private String productoId;
    private String codigo;
    private String nombre;
    private Float precio;
    private Long cantidad;

    /** true = chaleco (se fabrica con insumos), false = comprado a proveedor */
    private Boolean esProduccionPropia = false;

    /** Unidades mínimas reservadas para canal presencial/telefónico. No vendibles por web. */
    private Long stockMinimoReserva = 0L;

    /** Receta embebida: solo aplica para chalecos (esProduccionPropia = true) */
    private List<RecetaInsumo> receta = new ArrayList<>();

    public Productos() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProductoId() { return productoId; }
    public void setProductoId(String productoId) { this.productoId = productoId; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Float getPrecio() { return precio; }
    public void setPrecio(Float precio) { this.precio = precio; }

    public Long getCantidad() { return cantidad; }
    public void setCantidad(Long cantidad) { this.cantidad = cantidad; }

    public Boolean getEsProduccionPropia() { return esProduccionPropia; }
    public void setEsProduccionPropia(Boolean esProduccionPropia) { this.esProduccionPropia = esProduccionPropia; }

    public Long getStockMinimoReserva() { return stockMinimoReserva; }
    public void setStockMinimoReserva(Long stockMinimoReserva) { this.stockMinimoReserva = stockMinimoReserva; }

    public List<RecetaInsumo> getReceta() { return receta; }
    public void setReceta(List<RecetaInsumo> receta) { this.receta = receta; }

    /** Stock disponible para venta web = cantidad - stockMinimoReserva */
    public Long getStockDisponibleWeb() {
        long disponible = (cantidad != null ? cantidad : 0L) - (stockMinimoReserva != null ? stockMinimoReserva : 0L);
        return Math.max(disponible, 0L);
    }
}
