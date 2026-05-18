package com.produccion.modulo_produccion.repositorios;

import com.produccion.modulo_produccion.entidades.OrdenProduccion;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RepositorioOrdenesProduccion extends MongoRepository<OrdenProduccion, String> {
    List<OrdenProduccion> findByPedidoId(String pedidoId);
    List<OrdenProduccion> findByProductoId(String productoId);
}
