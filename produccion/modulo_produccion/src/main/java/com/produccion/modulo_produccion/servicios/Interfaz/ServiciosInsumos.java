package com.produccion.modulo_produccion.servicios.Interfaz;

import com.produccion.modulo_produccion.entidades.Insumos;

import java.util.List;

public interface ServiciosInsumos {
    List<Insumos> listar();
    Insumos crear(Insumos insumo);
    Insumos actualizar(String id, Insumos insumo);
    void eliminar(String id);
    Insumos obtenerPorId(String id);
}