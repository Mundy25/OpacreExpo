package mongo_backend.demo.repositorios;

import mongo_backend.demo.models.Pedido;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PedidoRepository extends MongoRepository<Pedido, String> {
}
