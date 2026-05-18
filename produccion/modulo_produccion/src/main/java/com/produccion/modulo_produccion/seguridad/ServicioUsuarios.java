package com.produccion.modulo_produccion.seguridad;

import com.produccion.modulo_produccion.repositorios.RepositorioUsuarios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServicioUsuarios implements UserDetailsService {

    @Autowired
    private RepositorioUsuarios repositorioUsuarios;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var usuario = repositorioUsuarios.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        var authorities = usuario.getRoles() == null
                ? List.of(new SimpleGrantedAuthority("ROLE_USER"))
                : usuario.getRoles().stream()
                        .map(SimpleGrantedAuthority::new)
                        .collect(Collectors.toList());

        return new User(usuario.getUsername(), usuario.getPassword(),
                usuario.isEnabled(), true, true, true, authorities);
    }
}