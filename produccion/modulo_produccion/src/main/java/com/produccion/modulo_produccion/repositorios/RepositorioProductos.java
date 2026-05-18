package com.produccion.modulo_produccion.repositorios;

import com.produccion.modulo_produccion.entidades.Productos;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface RepositorioProductos extends MongoRepository<Productos, String> {
    Optional<Productos> findByCodigo(String codigo);
}
