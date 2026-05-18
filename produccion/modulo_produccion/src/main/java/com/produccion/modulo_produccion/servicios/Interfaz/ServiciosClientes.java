package com.produccion.modulo_produccion.servicios.Interfaz;

import com.produccion.modulo_produccion.entidades.Clientes;
import java.util.List;

public interface ServiciosClientes {
    List<Clientes> listar();
    Clientes obtenerPorId(String id);
    Clientes crear(Clientes cliente);
    Clientes actualizar(String id, Clientes cliente);
    void eliminar(String id);
}