package com.produccion.modulo_produccion.servicios.Interfaz;

import com.produccion.modulo_produccion.entidades.Productos;
import com.produccion.modulo_produccion.entidades.RecetaInsumo;

import java.util.List;

public interface ServiciosProductos {
    List<Productos> listar();
    Productos crear(Productos producto);
    Productos actualizar(String id, Productos producto);
    void eliminar(String id);
    Productos obtenerPorId(String id);
    Productos obtenerPorCodigo(String codigo);

    /** Carga inicial de stock (solo admin, solo al arrancar el sistema) */
    Productos actualizarStock(String id, Long cantidad);

    /**
     * Descuenta stock al confirmar una venta web.
     * Valida que haya suficiente stock disponible para web
     * (cantidad - stockMinimoReserva >= cantidadSolicitada).
     */
    Productos descontarStock(String id, Long cantidad);

    Productos agregarInsumoReceta(String idProducto, RecetaInsumo insumo);
    Productos eliminarInsumoReceta(String idProducto, String insumoId);
}
