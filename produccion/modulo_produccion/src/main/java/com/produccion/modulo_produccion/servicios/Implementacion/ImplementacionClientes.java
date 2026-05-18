package com.produccion.modulo_produccion.servicios.Implementacion;

import com.produccion.modulo_produccion.entidades.Clientes;
import com.produccion.modulo_produccion.repositorios.RepositorioClientes;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosClientes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplementacionClientes implements ServiciosClientes {

    @Autowired
    private RepositorioClientes repositorio;

    @Override
    public List<Clientes> listar() {
        return repositorio.findAll();
    }

    @Override
    public Clientes obtenerPorId(String id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado: " + id));
    }

    @Override
    public Clientes crear(Clientes cliente) {
        return repositorio.save(cliente);
    }

    @Override
    public Clientes actualizar(String id, Clientes cliente) {
        Clientes existente = obtenerPorId(id);
        existente.setNombre(cliente.getNombre());
        existente.setIdentificacion(cliente.getIdentificacion());
        existente.setEmail(cliente.getEmail());
        existente.setPassword(cliente.getPassword());
        existente.setTelefono(cliente.getTelefono());
        existente.setFechaRegistro(cliente.getFechaRegistro());
        existente.setDirecciones(cliente.getDirecciones());
        return repositorio.save(existente);
    }

    @Override
    public void eliminar(String id) {
        repositorio.deleteById(id);
    }
}
