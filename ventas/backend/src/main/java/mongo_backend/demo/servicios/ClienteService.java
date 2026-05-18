package mongo_backend.demo.servicios;

import mongo_backend.demo.models.Cliente;
import mongo_backend.demo.repositorios.ClienteRepository;
import mongo_backend.demo.dto.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Optional<Cliente> registrarCliente(RegisterRequest request) {
        // Verificar si el email ya existe
        if (clienteRepository.existsByEmail(request.getEmail())) {
            return Optional.empty();
        }

        // Verificar si la identificación ya existe
        if (clienteRepository.existsByIdentificacion(request.getIdentificacion())) {
            return Optional.empty();
        }

        // Crear nuevo cliente
        Cliente cliente = new Cliente();
        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setIdentificacion(request.getIdentificacion());
        cliente.setEmail(request.getEmail());
        cliente.setPassword(passwordEncoder.encode(request.getPassword()));
        cliente.setTelefono(request.getTelefono());
        cliente.setDireccion(request.getDireccion());
        cliente.setDepartamento(request.getDepartamento());
        cliente.setCiudad(request.getCiudad());

        return Optional.of(clienteRepository.save(cliente));
    }

    public Optional<Cliente> buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email);
    }

    public boolean validarCredenciales(String email, String password) {
        Optional<Cliente> clienteOpt = clienteRepository.findByEmail(email);
        if (clienteOpt.isPresent() && clienteOpt.get().isActivo()) {
            return passwordEncoder.matches(password, clienteOpt.get().getPassword());
        }
        return false;
    }


    public Cliente actualizarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }
}