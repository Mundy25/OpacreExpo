package com.produccion.modulo_produccion.controladores;

import com.produccion.modulo_produccion.entidades.Compras;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosCompras;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
@CrossOrigin(origins = "*")
public class ControladorCompras {

    @Autowired
    private ServiciosCompras servicio;

    @GetMapping
    public List<Compras> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Compras obtener(@PathVariable String id) {
        return servicio.obtenerPorId(id);
    }

    @PostMapping
    public Compras crear(@RequestBody Compras compra) {
        return servicio.crear(compra);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        servicio.eliminar(id);
    }
}
