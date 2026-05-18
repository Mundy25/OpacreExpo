package com.produccion.modulo_produccion.entidades;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Colección: ordenes_produccion
 * - productoId: referencia por ID (no @DBRef) al producto a fabricar
 * - consumoInsumos: array embebido que registra qué insumos se usaron y cuánto
 *   (reemplaza la colección trazabilidad_produccion separada)
 */
@Document(collection = "ordenes_produccion")
public class OrdenProduccion {

    @Id
    private String id;

    private String ordenId;
    private String pedidoId;
    private String productoId;
    private String usuarioId;

    @Indexed(unique = true)
    private String codigo;

    private Long cantidad;
    private String estado;

    /** Trazabilidad embebida: consumo real de insumos durante la producción */
    private List<ConsumoInsumo> consumoInsumos = new ArrayList<>();

    public OrdenProduccion() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOrdenId() { return ordenId; }
    public void setOrdenId(String ordenId) { this.ordenId = ordenId; }

    public String getPedidoId() { return pedidoId; }
    public void setPedidoId(String pedidoId) { this.pedidoId = pedidoId; }

    public String getProductoId() { return productoId; }
    public void setProductoId(String productoId) { this.productoId = productoId; }

    public String getUsuarioId() { return usuarioId; }
    public void setUsuarioId(String usuarioId) { this.usuarioId = usuarioId; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public Long getCantidad() { return cantidad; }
    public void setCantidad(Long cantidad) { this.cantidad = cantidad; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public List<ConsumoInsumo> getConsumoInsumos() { return consumoInsumos; }
    public void setConsumoInsumos(List<ConsumoInsumo> consumoInsumos) { this.consumoInsumos = consumoInsumos; }
}
