package com.produccion.modulo_produccion.repositorios;

import com.produccion.modulo_produccion.entidades.Insumos;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RepositorioInsumos extends MongoRepository<Insumos, String> {

}