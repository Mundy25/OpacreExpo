//package mongo_backend.demo.controladores;
//
//import mongo_backend.demo.dto.AuthRequest;
//import mongo_backend.demo.dto.RegisterRequest;
//import mongo_backend.demo.models.Cliente;
//import mongo_backend.demo.servicios.ClienteService;
//import mongo_backend.demo.util.JwtUtil;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//
//    @Autowired
//    private ClienteService clienteService;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    @PostMapping("/register")
//    public ResponseEntity<?> registrarCliente(@Valid @RequestBody RegisterRequest request) {
//        Optional<Cliente> clienteOpt = clienteService.registrarCliente(request);
//
//        if (clienteOpt.isPresent()) {
//            Cliente cliente = clienteOpt.get();
//            String token = jwtUtil.generateToken(cliente.getEmail());
//
//            Map<String, Object> response = new HashMap<>();
//            response.put("success", true);
//            response.put("message", "Usuario registrado exitosamente");
//            response.put("token", token);
//            response.put("user", Map.of(
//                    "id", cliente.getId(),
//                    "nombre", cliente.getNombre(),
//                    "email", cliente.getEmail()
//            ));
//
//            return ResponseEntity.ok(response);
//        } else {
//            Map<String, Object> error = new HashMap<>();
//            error.put("success", false);
//            error.put("error", "El email o identificación ya están registrados");
//            return ResponseEntity.badRequest().body(error);
//        }
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest request) {
//        if (clienteService.validarCredenciales(request.getEmail(), request.getPassword())) {
//            Optional<Cliente> clienteOpt = clienteService.buscarPorEmail(request.getEmail());
//
//            if (clienteOpt.isPresent()) {
//                Cliente cliente = clienteOpt.get();
//                String token = jwtUtil.generateToken(cliente.getEmail());
//
//                Map<String, Object> response = new HashMap<>();
//                response.put("success", true);
//                response.put("message", "Login exitoso");
//                response.put("token", token);
//                response.put("user", Map.of(
//                        "id", cliente.getId(),
//                        "nombre", cliente.getNombre(),
//                        "email", cliente.getEmail()
//                ));
//
//                return ResponseEntity.ok(response);
//            }
//        }
//
//        Map<String, Object> error = new HashMap<>();
//        error.put("success", false);
//        error.put("error", "Credenciales inválidas");
//        return ResponseEntity.badRequest().body(error);
//    }
//}


package mongo_backend.demo.controladores;

import mongo_backend.demo.dto.AuthRequest;
import mongo_backend.demo.dto.RegisterRequest;
import mongo_backend.demo.models.Cliente;
import mongo_backend.demo.servicios.ClienteService;
import mongo_backend.demo.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> registrarCliente(@Valid @RequestBody RegisterRequest request) {
        Optional<Cliente> clienteOpt = clienteService.registrarCliente(request);

        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            String token = jwtUtil.generateToken(cliente.getEmail());

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Usuario registrado exitosamente");
            response.put("token", token);
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("id",        cliente.getId());
            userMap.put("nombre",    cliente.getNombre());
            userMap.put("email",     cliente.getEmail());
            userMap.put("direccion", cliente.getDireccion() != null ? cliente.getDireccion() : "");
            userMap.put("ciudad",    cliente.getCiudad()    != null ? cliente.getCiudad()    : "");
            response.put("user", userMap);

            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("error", "El email o identificación ya están registrados");
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest request) {
        if (clienteService.validarCredenciales(request.getEmail(), request.getPassword())) {
            Optional<Cliente> clienteOpt = clienteService.buscarPorEmail(request.getEmail());

            if (clienteOpt.isPresent()) {
                Cliente cliente = clienteOpt.get();
                String token = jwtUtil.generateToken(cliente.getEmail());

                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Login exitoso");
                response.put("token", token);
                Map<String, Object> userMap = new HashMap<>();
                userMap.put("id",        cliente.getId());
                userMap.put("nombre",    cliente.getNombre());
                userMap.put("email",     cliente.getEmail());
                userMap.put("direccion", cliente.getDireccion() != null ? cliente.getDireccion() : "");
                userMap.put("ciudad",    cliente.getCiudad()    != null ? cliente.getCiudad()    : "");
                response.put("user", userMap);

                return ResponseEntity.ok(response);
            }
        }

        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("error", "Credenciales inválidas");
        return ResponseEntity.badRequest().body(error);
    }
}