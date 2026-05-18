package com.produccion.modulo_produccion.controladores;

import com.produccion.modulo_produccion.entidades.Productos;
import com.produccion.modulo_produccion.entidades.RecetaInsumo;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosProductos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ControladorProductos {

    @Autowired
    private ServiciosProductos servicio;

    /** Catálogo completo con stock real — lo consume el frontend de ventas */
    @GetMapping
    public List<Productos> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Productos obtener(@PathVariable String id) {
        return servicio.obtenerPorId(id);
    }

    @GetMapping("/codigo/{codigo}")
    public Productos obtenerPorCodigo(@PathVariable String codigo) {
        return servicio.obtenerPorCodigo(codigo);
    }

    @PostMapping
    public Productos crear(@RequestBody Productos producto) {
        return servicio.crear(producto);
    }

    /** Edita datos del producto pero NO la cantidad (el stock se maneja por endpoints dedicados) */
    @PutMapping("/{id}")
    public Productos actualizar(@PathVariable String id, @RequestBody Productos producto) {
        return servicio.actualizar(id, producto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        servicio.eliminar(id);
    }

    /**
     * Carga inicial de stock — solo para el arranque del sistema o ajustes de admin.
     * Body: { "cantidad": 50 }
     */
    @PutMapping("/{id}/stock")
    public ResponseEntity<?> actualizarStock(
            @PathVariable String id,
            @RequestBody Map<String, Long> body) {
        try {
            Long cantidad = body.get("cantidad");
            if (cantidad == null) return ResponseEntity.badRequest().body("Se requiere el campo 'cantidad'");
            return ResponseEntity.ok(servicio.actualizarStock(id, cantidad));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Descuenta stock al confirmar una venta web.
     * Lo llama ventas-backend, no el usuario directamente.
     * Body: { "cantidad": 3 }
     */
    @PutMapping("/{id}/descontar")
    public ResponseEntity<?> descontarStock(
            @PathVariable String id,
            @RequestBody Map<String, Long> body) {
        try {
            Long cantidad = body.get("cantidad");
            if (cantidad == null) return ResponseEntity.badRequest().body("Se requiere el campo 'cantidad'");
            if (cantidad <= 0) return ResponseEntity.badRequest().body("La cantidad debe ser mayor a 0");
            return ResponseEntity.ok(servicio.descontarStock(id, cantidad));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /** Agrega o actualiza un insumo en la receta embebida */
    @PostMapping("/{id}/receta")
    public Productos agregarInsumoReceta(@PathVariable String id, @RequestBody RecetaInsumo insumo) {
        return servicio.agregarInsumoReceta(id, insumo);
    }

    /** Elimina un insumo de la receta embebida */
    @DeleteMapping("/{id}/receta/{insumoId}")
    public Productos eliminarInsumoReceta(@PathVariable String id, @PathVariable String insumoId) {
        return servicio.eliminarInsumoReceta(id, insumoId);
    }
}
