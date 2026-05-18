package com.produccion.modulo_produccion.controladores;

import com.produccion.modulo_produccion.entidades.ConsumoInsumo;
import com.produccion.modulo_produccion.entidades.OrdenProduccion;
import com.produccion.modulo_produccion.entidades.Productos;
import com.produccion.modulo_produccion.repositorios.RepositorioProductos;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosOrdenProduccion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordenes_de_produccion")
@CrossOrigin(origins = "*")
public class ControladorOrdenproduccion {

    @Autowired
    private ServiciosOrdenProduccion servicio;

    @Autowired
    private RepositorioProductos repoProductos;

    @PostMapping
    public OrdenProduccion crearOrden(
            @RequestParam String codigoProducto,
            @RequestParam Long cantidad) {
        return servicio.crearOrden(codigoProducto, cantidad);
    }

    @GetMapping
    public List<OrdenProduccion> listarOrdenes() {
        return servicio.listarOrdenes();
    }

    @GetMapping("/productos")
    public List<Productos> listarProductos() {
        return repoProductos.findAll();
    }

    @PutMapping("/procesar/{id}")
    public OrdenProduccion procesarOrden(@PathVariable String id) {
        return servicio.procesarOrden(id);
    }

    /**
     * Registra manualmente un consumo adicional de insumo en la orden.
     * La trazabilidad queda embebida en el array consumoInsumos de la orden.
     */
    @PostMapping("/{id}/consumo")
    public OrdenProduccion registrarConsumo(@PathVariable String id, @RequestBody ConsumoInsumo consumo) {
        return servicio.registrarConsumo(id, consumo);
    }
}
