package com.produccion.modulo_produccion.repositorios;

import com.produccion.modulo_produccion.entidades.Compras;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RepositorioCompras extends MongoRepository<Compras, String> {
}
