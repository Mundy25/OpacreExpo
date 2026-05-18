package com.produccion.modulo_produccion.servicios.Implementacion;

import com.produccion.modulo_produccion.entidades.Productos;
import com.produccion.modulo_produccion.entidades.RecetaInsumo;
import com.produccion.modulo_produccion.repositorios.RepositorioProductos;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosProductos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplementacionProductos implements ServiciosProductos {

    @Autowired
    private RepositorioProductos repositorio;

    @Override
    public List<Productos> listar() {
        return repositorio.findAll();
    }

    @Override
    public Productos crear(Productos producto) {
        if (producto.getCantidad() == null) producto.setCantidad(0L);
        if (producto.getStockMinimoReserva() == null) producto.setStockMinimoReserva(0L);
        if (producto.getEsProduccionPropia() == null) producto.setEsProduccionPropia(false);
        return repositorio.save(producto);
    }

    @Override
    public Productos actualizar(String id, Productos producto) {
        Productos p = obtenerPorId(id);
        p.setCodigo(producto.getCodigo());
        p.setNombre(producto.getNombre());
        p.setPrecio(producto.getPrecio());
        p.setEsProduccionPropia(producto.getEsProduccionPropia());
        p.setStockMinimoReserva(producto.getStockMinimoReserva());
        // cantidad NO se actualiza aquí — solo por actualizarStock, descontarStock o producción
        return repositorio.save(p);
    }

    @Override
    public void eliminar(String id) {
        repositorio.deleteById(id);
    }

    @Override
    public Productos obtenerPorId(String id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + id));
    }

    @Override
    public Productos obtenerPorCodigo(String codigo) {
        return repositorio.findByCodigo(codigo)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con código: " + codigo));
    }

    /**
     * Carga inicial de stock — solo para el arranque del sistema.
     * No valida límites, simplemente establece la cantidad.
     */
    @Override
    public Productos actualizarStock(String id, Long cantidad) {
        if (cantidad < 0) throw new RuntimeException("La cantidad no puede ser negativa");
        Productos p = obtenerPorId(id);
        p.setCantidad(cantidad);
        return repositorio.save(p);
    }

    /**
     * Descuenta stock al confirmar una venta web.
     * Valida:
     * 1. Que el stock disponible para web sea suficiente
     *    (cantidad - stockMinimoReserva >= cantidadSolicitada)
     */
    @Override
    public Productos descontarStock(String id, Long cantidad) {
        Productos p = obtenerPorId(id);
        Long disponibleWeb = p.getStockDisponibleWeb();

        if (disponibleWeb < cantidad) {
            throw new RuntimeException(
                "Stock insuficiente para '" + p.getNombre() + "'. " +
                "Disponible para web: " + disponibleWeb + " unidades."
            );
        }

        p.setCantidad(p.getCantidad() - cantidad);
        return repositorio.save(p);
    }

    @Override
    public Productos agregarInsumoReceta(String idProducto, RecetaInsumo insumo) {
        Productos p = obtenerPorId(idProducto);
        p.getReceta().removeIf(r -> r.getInsumoId().equals(insumo.getInsumoId()));
        p.getReceta().add(insumo);
        return repositorio.save(p);
    }

    @Override
    public Productos eliminarInsumoReceta(String idProducto, String insumoId) {
        Productos p = obtenerPorId(idProducto);
        p.getReceta().removeIf(r -> r.getInsumoId().equals(insumoId));
        return repositorio.save(p);
    }
}
