package com.produccion.modulo_produccion.entidades;

/**
 * Subdocumento embebido dentro de Productos.
 * Representa un insumo requerido en la receta de fabricación del producto.
 * NO es una colección independiente — vive dentro del array "receta" de cada producto.
 */
public class RecetaInsumo {

    private String insumoId;
    private String nombre;
    private Long cantidadNecesaria;

    public RecetaInsumo() {}

    public String getInsumoId() { return insumoId; }
    public void setInsumoId(String insumoId) { this.insumoId = insumoId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Long getCantidadNecesaria() { return cantidadNecesaria; }
    public void setCantidadNecesaria(Long cantidadNecesaria) { this.cantidadNecesaria = cantidadNecesaria; }
}
