package com.produccion.modulo_produccion.servicios.Interfaz;

import com.produccion.modulo_produccion.entidades.Compras;

import java.util.List;

public interface ServiciosCompras {
    List<Compras> listar();
    Compras crear(Compras compra);
    Compras obtenerPorId(String id);
    void eliminar(String id);
}
