package com.produccion.modulo_produccion.controladores;

import com.produccion.modulo_produccion.entidades.DetallePedido;
import com.produccion.modulo_produccion.entidades.Pedidos;
import com.produccion.modulo_produccion.entidades.Productos;
import com.produccion.modulo_produccion.repositorios.RepositorioPedidos;
import com.produccion.modulo_produccion.repositorios.RepositorioProductos;
import com.produccion.modulo_produccion.repositorios.RepositorioCompras;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosPedidos;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosOrdenProduccion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class ControladorPedidos {

    @Autowired private ServiciosPedidos servicio;
    @Autowired private ServiciosOrdenProduccion servicioOrden;
    @Autowired private RepositorioPedidos repositorioPedidos;
    @Autowired private RepositorioProductos repositorioProductos;

    @GetMapping
    public List<Pedidos> listar() { return servicio.listar(); }

    @GetMapping("/estado/{estado}")
    public List<Pedidos> listarPorEstado(@PathVariable String estado) {
        return servicio.listarPorEstado(estado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedidos> obtener(@PathVariable String id) {
        try { return ResponseEntity.ok(servicio.obtenerPorId(id)); }
        catch (RuntimeException e) { return ResponseEntity.notFound().build(); }
    }

    /**
     * Recibe pedidos de DOS orígenes:
     *
     * 1. Canal WEB — viene de ventas-backend.
     *    El stock ya fue descontado en produccion-backend antes de llegar aquí.
     *    Solo se guarda el pedido como registro. NO crea OrdenProduccion.
     *
     * 2. Canal PRESENCIAL / TELEFONICO — lo registra el operario directamente.
     *    Por cada producto:
     *    - Si hay stock → descuenta stock y confirma
     *    - Si no hay stock y es chaleco → crea OrdenProduccion PENDIENTE
     *    - Si no hay stock y no es chaleco → lanza error (debe registrar Compra primero)
     */
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Pedidos pedido) {
        try {
            // Evitar duplicados si viene de ventas-backend
            if (pedido.getPedidoId() != null && repositorioPedidos.existsByPedidoId(pedido.getPedidoId())) {
                return ResponseEntity.ok(repositorioPedidos.findAll().stream()
                        .filter(p -> pedido.getPedidoId().equals(p.getPedidoId()))
                        .findFirst().orElse(pedido));
            }

            Pedidos nuevo = servicio.crear(pedido);
            String canal = pedido.getCanal() != null ? pedido.getCanal().toUpperCase() : "WEB";

            // Canal WEB — solo registrar, stock ya descontado en produccion por ventas
            if ("WEB".equals(canal)) {
                return ResponseEntity.ok(nuevo);
            }

            // Canal PRESENCIAL o TELEFONICO — gestionar stock por cada producto
            if (nuevo.getDetalles() != null) {
                for (DetallePedido detalle : nuevo.getDetalles()) {
                    if (detalle.getProductoId() == null || detalle.getCantidad() <= 0) continue;

                    try {
                        Productos producto = repositorioProductos.findByCodigo(detalle.getProductoId())
                                .orElse(null);

                        if (producto == null) {
                            System.err.println("Producto no encontrado: " + detalle.getProductoId());
                            continue;
                        }

                        long stockActual = producto.getCantidad() != null ? producto.getCantidad() : 0L;

                        if (stockActual >= detalle.getCantidad()) {
                            // Hay stock → descontar directamente
                            producto.setCantidad(stockActual - detalle.getCantidad());
                            repositorioProductos.save(producto);
                        } else if (Boolean.TRUE.equals(producto.getEsProduccionPropia())) {
                            // Sin stock pero es chaleco → crear OrdenProduccion PENDIENTE
                            servicioOrden.crearOrdenDesdePedido(
                                    detalle.getProductoId(),
                                    (long) detalle.getCantidad(),
                                    nuevo.getId()
                            );
                        } else {
                            // Sin stock y no es chaleco → informar, no bloquear el pedido
                            System.err.println(
                                "Sin stock para '" + producto.getNombre() + "'. " +
                                "Registre una Compra a proveedor para reabastecer."
                            );
                        }
                    } catch (Exception e) {
                        System.err.println("Error procesando detalle " + detalle.getProductoId() + ": " + e.getMessage());
                    }
                }
            }

            return ResponseEntity.ok(nuevo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedidos> actualizar(@PathVariable String id, @RequestBody Pedidos pedido) {
        try { return ResponseEntity.ok(servicio.actualizar(id, pedido)); }
        catch (RuntimeException e) { return ResponseEntity.notFound().build(); }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
