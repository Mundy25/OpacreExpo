package com.produccion.modulo_produccion.servicios.Interfaz;

import com.produccion.modulo_produccion.entidades.ConsumoInsumo;
import com.produccion.modulo_produccion.entidades.OrdenProduccion;

import java.util.List;

public interface ServiciosOrdenProduccion {
    OrdenProduccion crearOrden(String codigoProducto, Long cantidad);
    OrdenProduccion crearOrdenDesdePedido(String codigoProducto, Long cantidad, String pedidoId);
    List<OrdenProduccion> listarOrdenes();
    OrdenProduccion procesarOrden(String idOrden);
    OrdenProduccion registrarConsumo(String idOrden, ConsumoInsumo consumo);
}
