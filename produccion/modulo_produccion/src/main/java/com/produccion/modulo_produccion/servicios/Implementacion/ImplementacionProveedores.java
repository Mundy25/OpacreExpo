package com.produccion.modulo_produccion.servicios.Implementacion;

import com.produccion.modulo_produccion.entidades.Proveedores;
import com.produccion.modulo_produccion.repositorios.RepositorioProveedores;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosProveedores;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplementacionProveedores implements ServiciosProveedores {

    @Autowired
    private RepositorioProveedores repositorio;

    @Override
    public List<Proveedores> listar() {
        return repositorio.findAll();
    }

    @Override
    public Proveedores obtenerPorId(String id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado: " + id));
    }

    @Override
    public Proveedores crear(Proveedores proveedor) {
        return repositorio.save(proveedor);
    }

    @Override
    public Proveedores actualizar(String id, Proveedores proveedor) {
        Proveedores existente = obtenerPorId(id);
        existente.setNombre(proveedor.getNombre());
        existente.setTelefono(proveedor.getTelefono());
        existente.setCorreo(proveedor.getCorreo());
        existente.setDireccion(proveedor.getDireccion());
        return repositorio.save(existente);
    }

    @Override
    public void eliminar(String id) {
        repositorio.deleteById(id);
    }
}
