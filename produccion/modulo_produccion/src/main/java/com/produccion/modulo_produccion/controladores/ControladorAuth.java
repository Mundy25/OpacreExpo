package com.produccion.modulo_produccion.controladores;

import com.produccion.modulo_produccion.dto.AuthDto.*;
import com.produccion.modulo_produccion.entidades.Usuario;
import com.produccion.modulo_produccion.repositorios.RepositorioUsuarios;
import com.produccion.modulo_produccion.seguridad.*;

import java.io.IOException;
import jakarta.servlet.http.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class ControladorAuth {

    @Autowired private AuthenticationManager authManager;
    @Autowired private ServicioUsuarios servicioUsuarios;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private RepositorioUsuarios repositorioUsuarios;
    @Autowired private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String paginaLogin() { return "login"; }

    @GetMapping("/registro")
    public String paginaRegistro() { return "registro"; }

    @GetMapping("/")
public void paginaInicio(HttpServletResponse response) throws IOException {
    response.sendRedirect("/index.html");
}

    @PostMapping("/api/auth/login")
    @ResponseBody
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req,
                                   HttpServletResponse res) {
        try {
            authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username(), req.password()));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401)
                    .body(new MensajeRespuesta("Usuario o contraseña incorrectos", false));
        }

        var userDetails = servicioUsuarios.loadUserByUsername(req.username());
        String token = jwtUtil.generarToken(userDetails);

        Cookie cookie = new Cookie("jwt", token);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(86400);
        res.addCookie(cookie);

        return ResponseEntity.ok(new AuthRespuesta(token, req.username(), "Login exitoso"));
    }

    @PostMapping("/api/auth/registro")
    @ResponseBody
    public ResponseEntity<?> registro(@Valid @RequestBody RegistroRequest req) {
        if (repositorioUsuarios.existsByUsername(req.username()))
            return ResponseEntity.badRequest()
                    .body(new MensajeRespuesta("El usuario ya existe", false));

        if (repositorioUsuarios.existsByEmail(req.email()))
            return ResponseEntity.badRequest()
                    .body(new MensajeRespuesta("El email ya está registrado", false));

        var usuario = new Usuario();
        usuario.setUsername(req.username());
        usuario.setEmail(req.email());
        usuario.setPassword(passwordEncoder.encode(req.password()));
        usuario.setRoles(List.of("ROLE_USER"));
        repositorioUsuarios.save(usuario);

        return ResponseEntity.ok(new MensajeRespuesta("Usuario creado correctamente", true));
    }

    @PostMapping("/api/auth/logout")
    @ResponseBody
    public ResponseEntity<?> logout(HttpServletResponse res) {
        Cookie cookie = new Cookie("jwt", "");
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        res.addCookie(cookie);
        return ResponseEntity.ok(new MensajeRespuesta("Sesión cerrada", true));
    }
}