package mongo_backend.demo.repositorios;


import mongo_backend.demo.models.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface ClienteRepository extends MongoRepository<Cliente, String> {
    Optional<Cliente> findByEmail(String email);
    Optional<Cliente> findByIdentificacion(String identificacion);
    boolean existsByEmail(String email);
    boolean existsByIdentificacion(String identificacion);
}