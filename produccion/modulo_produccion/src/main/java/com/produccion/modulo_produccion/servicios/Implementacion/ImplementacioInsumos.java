package com.produccion.modulo_produccion.servicios.Implementacion;

import com.produccion.modulo_produccion.entidades.Insumos;
import com.produccion.modulo_produccion.repositorios.RepositorioInsumos;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosInsumos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplementacioInsumos implements ServiciosInsumos {

    @Autowired
    private RepositorioInsumos repositorio;

    @Override
    public List<Insumos> listar() {
        return repositorio.findAll();
    }

    @Override
    public Insumos crear(Insumos insumo) {
        return repositorio.save(insumo);
    }

    @Override
    public Insumos actualizar(String id, Insumos insumo) {
        Insumos i = obtenerPorId(id);
        i.setCodigo(insumo.getCodigo());
        i.setNombre(insumo.getNombre());
        i.setPrecioUnitario(insumo.getPrecioUnitario());
        i.setCantidad(insumo.getCantidad());
        i.setEstado(insumo.getEstado());
        return repositorio.save(i);
    }

    @Override
    public void eliminar(String id) {
        repositorio.deleteById(id);
    }

    @Override
    public Insumos obtenerPorId(String id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado"));
    }
}