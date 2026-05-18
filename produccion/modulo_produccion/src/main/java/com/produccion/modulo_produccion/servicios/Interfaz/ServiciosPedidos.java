package com.produccion.modulo_produccion.servicios.Interfaz;

import com.produccion.modulo_produccion.entidades.Pedidos;

import java.util.List;

public interface ServiciosPedidos {
    List<Pedidos> listar();
    List<Pedidos> listarPorEstado(String estado);
    Pedidos obtenerPorId(String id);
    Pedidos crear(Pedidos pedido);
    Pedidos actualizar(String id, Pedidos pedido);
    void eliminar(String id);
}