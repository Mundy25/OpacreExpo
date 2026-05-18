package com.produccion.modulo_produccion.repositorios;

import com.produccion.modulo_produccion.entidades.Clientes;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RepositorioClientes extends MongoRepository<Clientes, String> {
}