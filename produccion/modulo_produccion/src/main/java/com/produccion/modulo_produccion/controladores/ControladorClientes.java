package com.produccion.modulo_produccion.controladores;

import com.produccion.modulo_produccion.entidades.Clientes;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosClientes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ControladorClientes {

    @Autowired
    private ServiciosClientes servicio;

    @GetMapping
    public List<Clientes> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Clientes> obtener(@PathVariable String id) {
        try {
            return ResponseEntity.ok(servicio.obtenerPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Clientes> crear(@RequestBody Clientes cliente) {
        return ResponseEntity.ok(servicio.crear(cliente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Clientes> actualizar(@PathVariable String id, @RequestBody Clientes cliente) {
        try {
            return ResponseEntity.ok(servicio.actualizar(id, cliente));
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