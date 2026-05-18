package com.produccion.modulo_produccion.controladores;

import com.produccion.modulo_produccion.entidades.Proveedores;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosProveedores;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
@CrossOrigin(origins = "*")
public class ControladorProveedores {

    @Autowired
    private ServiciosProveedores servicio;

    @GetMapping
    public List<Proveedores> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proveedores> obtener(@PathVariable String id) {
        try {
            return ResponseEntity.ok(servicio.obtenerPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Proveedores> crear(@RequestBody Proveedores proveedor) {
        return ResponseEntity.ok(servicio.crear(proveedor));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Proveedores> actualizar(@PathVariable String id, @RequestBody Proveedores proveedor) {
        try {
            return ResponseEntity.ok(servicio.actualizar(id, proveedor));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}