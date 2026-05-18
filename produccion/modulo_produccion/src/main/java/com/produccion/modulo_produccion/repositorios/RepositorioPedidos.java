package com.produccion.modulo_produccion.repositorios;

import com.produccion.modulo_produccion.entidades.Pedidos;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RepositorioPedidos extends MongoRepository<Pedidos, String> {
    List<Pedidos> findByEstadoProduccion(String estado);
    boolean existsByPedidoId(String pedidoId);
}