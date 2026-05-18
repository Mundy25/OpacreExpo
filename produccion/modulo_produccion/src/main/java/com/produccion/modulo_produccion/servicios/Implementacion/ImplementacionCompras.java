package com.produccion.modulo_produccion.servicios.Implementacion;

import com.produccion.modulo_produccion.entidades.Compras;
import com.produccion.modulo_produccion.entidades.DetalleCompra;
import com.produccion.modulo_produccion.repositorios.RepositorioCompras;
import com.produccion.modulo_produccion.repositorios.RepositorioInsumos;
import com.produccion.modulo_produccion.repositorios.RepositorioProductos;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosCompras;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplementacionCompras implements ServiciosCompras {

    @Autowired private RepositorioCompras repositorio;
    @Autowired private RepositorioInsumos repoInsumos;
    @Autowired private RepositorioProductos repoProductos;

    @Override
    public List<Compras> listar() {
        return repositorio.findAll();
    }

    /**
     * Al crear una compra, sube automáticamente el stock de cada ítem:
     * - Si el detalle tiene insumoId  → sube stock del insumo  (compra de materiales para chalecos)
     * - Si el detalle tiene productoId → sube stock del producto (compra de productos terminados a proveedor)
     */
    @Override
    public Compras crear(Compras compra) {
        Compras guardada = repositorio.save(compra);

        for (DetalleCompra detalle : compra.getDetalles()) {
            if (detalle.getInsumoId() != null && !detalle.getInsumoId().isBlank()) {
                // Compra de insumo → sube stock de insumos
                repoInsumos.findById(detalle.getInsumoId()).ifPresent(insumo -> {
                    insumo.setCantidad(insumo.getCantidad() + detalle.getCantidad());
                    repoInsumos.save(insumo);
                });

            } else if (detalle.getProductoId() != null && !detalle.getProductoId().isBlank()) {
                // Compra de producto terminado → sube stock del producto
                repoProductos.findById(detalle.getProductoId()).ifPresent(producto -> {
                    long stockActual = producto.getCantidad() != null ? producto.getCantidad() : 0L;
                    producto.setCantidad(stockActual + detalle.getCantidad());
                    repoProductos.save(producto);
                });
            }
        }

        return guardada;
    }

    @Override
    public Compras obtenerPorId(String id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada: " + id));
    }

    @Override
    public void eliminar(String id) {
        repositorio.deleteById(id);
    }
}
