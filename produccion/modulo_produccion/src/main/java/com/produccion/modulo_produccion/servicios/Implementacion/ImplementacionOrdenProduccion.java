package com.produccion.modulo_produccion.servicios.Implementacion;

import com.produccion.modulo_produccion.entidades.*;
import com.produccion.modulo_produccion.repositorios.*;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosOrdenProduccion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ImplementacionOrdenProduccion implements ServiciosOrdenProduccion {

    @Autowired private RepositorioProductos repoProductos;
    @Autowired private RepositorioInsumos repoInsumos;
    @Autowired private RepositorioOrdenesProduccion repoOrdenes;

    /**
     * Crea una orden de producción desde el panel interno (canal presencial/telefónico).
     * Solo aplica para chalecos (esProduccionPropia = true).
     * Si hay stock suficiente, descuenta directamente.
     * Si no hay stock, crea la orden como PENDIENTE para fabricar.
     */
    @Override
    public OrdenProduccion crearOrden(String codigoProducto, Long cantidad) {
        return construirOrden(codigoProducto, cantidad, null);
    }

    @Override
    public OrdenProduccion crearOrdenDesdePedido(String codigoProducto, Long cantidad, String pedidoId) {
        return construirOrden(codigoProducto, cantidad, pedidoId);
    }

    private OrdenProduccion construirOrden(String codigoProducto, Long cantidad, String pedidoId) {
        Productos producto = repoProductos.findByCodigo(codigoProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + codigoProducto));

        String codigo = "ORD-" + String.format("%05d", repoOrdenes.count() + 1);

        OrdenProduccion orden = new OrdenProduccion();
        orden.setCodigo(codigo);
        orden.setProductoId(producto.getId());
        orden.setCantidad(cantidad);
        if (pedidoId != null) orden.setPedidoId(pedidoId);

        // Si hay stock suficiente (incluyendo reserva presencial) → descuenta directo
        if (producto.getCantidad() != null && producto.getCantidad() >= cantidad) {
            producto.setCantidad(producto.getCantidad() - cantidad);
            repoProductos.save(producto);
            orden.setEstado("COMPLETADA_DESDE_STOCK");
        } else {
            // No hay stock → fabricar (solo válido para chalecos)
            if (!Boolean.TRUE.equals(producto.getEsProduccionPropia())) {
                throw new RuntimeException(
                    "El producto '" + producto.getNombre() + "' no es de producción propia. " +
                    "Registre una Compra a proveedor para reabastecer el stock."
                );
            }
            orden.setEstado("PENDIENTE");
        }

        return repoOrdenes.save(orden);
    }

    @Override
    public List<OrdenProduccion> listarOrdenes() {
        return repoOrdenes.findAll();
    }

    /**
     * Procesa una orden PENDIENTE de fabricación de chalecos:
     * 1. Verifica stock de insumos según receta embebida
     * 2. Descuenta insumos
     * 3. Registra consumoInsumos[] en la orden (trazabilidad embebida)
     * 4. Incrementa stock del chaleco
     */
    @Override
    public OrdenProduccion procesarOrden(String idOrden) {
        OrdenProduccion orden = repoOrdenes.findById(idOrden)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada: " + idOrden));

        if (!"PENDIENTE".equals(orden.getEstado())) {
            throw new RuntimeException("Solo se pueden procesar órdenes en estado PENDIENTE. Estado actual: " + orden.getEstado());
        }

        Productos producto = repoProductos.findById(orden.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto de la orden no encontrado"));

        if (!Boolean.TRUE.equals(producto.getEsProduccionPropia())) {
            throw new RuntimeException("Solo se fabrican chalecos. Este producto no es de producción propia.");
        }

        List<RecetaInsumo> receta = producto.getReceta();
        if (receta == null || receta.isEmpty()) {
            throw new RuntimeException("El producto no tiene receta de fabricación definida.");
        }

        // Verificar stock de insumos
        for (RecetaInsumo ri : receta) {
            Insumos insumo = repoInsumos.findById(ri.getInsumoId())
                    .orElseThrow(() -> new RuntimeException("Insumo no encontrado: " + ri.getInsumoId()));
            long necesario = ri.getCantidadNecesaria() * orden.getCantidad();
            if (insumo.getCantidad() < necesario) {
                throw new RuntimeException(
                    "Stock insuficiente de '" + insumo.getNombre() + "'. " +
                    "Necesario: " + necesario + ", Disponible: " + insumo.getCantidad()
                );
            }
        }

        // Descontar insumos y registrar trazabilidad embebida
        String hoy = LocalDate.now().toString();
        for (RecetaInsumo ri : receta) {
            Insumos insumo = repoInsumos.findById(ri.getInsumoId()).get();
            long necesario = ri.getCantidadNecesaria() * orden.getCantidad();

            insumo.setCantidad(insumo.getCantidad() - necesario);
            repoInsumos.save(insumo);

            ConsumoInsumo consumo = new ConsumoInsumo();
            consumo.setInsumoId(ri.getInsumoId());
            consumo.setCantidadUsada(necesario);
            consumo.setFechaConsumo(hoy);
            orden.getConsumoInsumos().add(consumo);
        }

        // Incrementar stock del chaleco fabricado
        producto.setCantidad((producto.getCantidad() != null ? producto.getCantidad() : 0L) + orden.getCantidad());
        repoProductos.save(producto);

        orden.setEstado("PROCESADA");
        return repoOrdenes.save(orden);
    }

    @Override
    public OrdenProduccion registrarConsumo(String idOrden, ConsumoInsumo consumo) {
        OrdenProduccion orden = repoOrdenes.findById(idOrden)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada: " + idOrden));
        orden.getConsumoInsumos().add(consumo);
        return repoOrdenes.save(orden);
    }
}
