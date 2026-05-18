package com.produccion.modulo_produccion.servicios.Interfaz;

import com.produccion.modulo_produccion.entidades.Proveedores;
import java.util.List;

public interface ServiciosProveedores {
    List<Proveedores> listar();
    Proveedores obtenerPorId(String id);
    Proveedores crear(Proveedores proveedor);
    Proveedores actualizar(String id, Proveedores proveedor);
    void eliminar(String id);
}