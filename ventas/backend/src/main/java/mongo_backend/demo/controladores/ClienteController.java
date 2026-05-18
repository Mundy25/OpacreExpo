package mongo_backend.demo.controladores;

import mongo_backend.demo.models.Cliente;
import mongo_backend.demo.servicios.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "http://localhost:5173")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // Obtener perfil del cliente autenticado
    @GetMapping("/perfil")
    public ResponseEntity<?> obtenerPerfil(@AuthenticationPrincipal String email) {
        if (email == null) {
            return ResponseEntity.status(401).body(crearErrorResponse("No autorizado"));
        }

        Optional<Cliente> clienteOpt = clienteService.buscarPorEmail(email);
        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            Map<String, Object> clienteResponse = crearClienteResponse(cliente);
            return ResponseEntity.ok(crearSuccessResponse("Perfil obtenido", clienteResponse));
        }

        return ResponseEntity.status(404).body(crearErrorResponse("Cliente no encontrado"));
    }

    // Actualizar perfil del cliente
    @PutMapping("/perfil")
    public ResponseEntity<?> actualizarPerfil(
            @AuthenticationPrincipal String email,
            @Valid @RequestBody ActualizarClienteRequest request) {

        Optional<Cliente> clienteOpt = clienteService.buscarPorEmail(email);
        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();

            // Actualizar campos
            cliente.setNombre(request.getNombre());
            cliente.setApellido(request.getApellido());
            cliente.setTelefono(request.getTelefono());
            cliente.setDireccion(request.getDireccion());
            cliente.setDepartamento(request.getDepartamento());
            cliente.setCiudad(request.getCiudad());

            Cliente clienteActualizado = clienteService.actualizarCliente(cliente);
            Map<String, Object> clienteResponse = crearClienteResponse(clienteActualizado);

            return ResponseEntity.ok(crearSuccessResponse("Perfil actualizado", clienteResponse));
        }

        return ResponseEntity.status(404).body(crearErrorResponse("Cliente no encontrado"));
    }

    // Métodos auxiliares
    private Map<String, Object> crearClienteResponse(Cliente cliente) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", cliente.getId());
        response.put("nombre", cliente.getNombre());
        response.put("apellido", cliente.getApellido());
        response.put("email", cliente.getEmail());
        response.put("telefono", cliente.getTelefono());
        response.put("direccion", cliente.getDireccion());
        response.put("departamento", cliente.getDepartamento());
        response.put("ciudad", cliente.getCiudad());
        response.put("fechaRegistro", cliente.getFechaRegistro());
        return response;
    }

    private Map<String, Object> crearSuccessResponse(String message, Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", message);
        response.put("data", data);
        return response;
    }

    private Map<String, Object> crearErrorResponse(String error) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("error", error);
        return response;
    }

    // Clase DTO para actualizar cliente
    public static class ActualizarClienteRequest {
        private String nombre;
        private String apellido;
        private String telefono;
        private String direccion;
        private String departamento;
        private String ciudad;

        // Getters y Setters
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getApellido() { return apellido; }
        public void setApellido(String apellido) { this.apellido = apellido; }
        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }
        public String getDireccion() { return direccion; }
        public void setDireccion(String direccion) { this.direccion = direccion; }
        public String getDepartamento() { return departamento; }
        public void setDepartamento(String departamento) { this.departamento = departamento; }
        public String getCiudad() { return ciudad; }
        public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    }
}
