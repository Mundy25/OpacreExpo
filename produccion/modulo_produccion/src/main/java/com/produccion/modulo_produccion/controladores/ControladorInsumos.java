package com.produccion.modulo_produccion.controladores;

import com.produccion.modulo_produccion.entidades.Insumos;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosInsumos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/insumos")
@CrossOrigin(origins = "*")
public class ControladorInsumos {

    @Autowired
    private ServiciosInsumos servicio;

    @GetMapping
    public List<Insumos> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Insumos obtener(@PathVariable String id) {
        return servicio.obtenerPorId(id);
    }

    @PostMapping
    public Insumos crear(@RequestBody Insumos insumo) {
        return servicio.crear(insumo);
    }

    @PutMapping("/{id}")
    public Insumos actualizar(@PathVariable String id, @RequestBody Insumos insumo) {
        return servicio.actualizar(id, insumo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        servicio.eliminar(id);
    }
}