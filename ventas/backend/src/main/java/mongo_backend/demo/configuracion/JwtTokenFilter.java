package mongo_backend.demo.configuracion;

import mongo_backend.demo.util.JwtUtil;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtTokenFilter.class);
    private final JwtUtil jwtUtil;

    public JwtTokenFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String path = request.getServletPath();
        logger.info(" Filtro JWT - Path: {}", path);


        if (path.startsWith("/api/auth")) {
            logger.info("✅ Ruta pública, saltando validación");
            filterChain.doFilter(request, response);
            return;
        }


        String token = extractToken(request);
        logger.info("🎫 Token extraído: {}", token != null ? "SÍ" : "NO");

        if (token != null) {
            boolean isValid = jwtUtil.validateToken(token);
            logger.info("✓ Token válido: {}", isValid);

            if (isValid) {
                String email = jwtUtil.extractEmail(token);
                logger.info("📧 Email del token: {}", email);

                if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(email, null, null);
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    logger.info("✅ Usuario autenticado: {}", email);
                }
            } else {
                logger.warn(" Token inválido o expirado");
            }
        } else {
            logger.warn("⚠️ No se encontró token en el header");
        }

        filterChain.doFilter(request, response);
    }

    private String extractToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        logger.debug("Authorization header: {}", bearerToken);

        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}