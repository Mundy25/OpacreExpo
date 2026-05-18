package com.produccion.modulo_produccion.repositorios;

import com.produccion.modulo_produccion.entidades.Proveedores;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RepositorioProveedores extends MongoRepository<Proveedores, String> {
}