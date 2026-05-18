package com.produccion.modulo_produccion.dto;

import jakarta.validation.constraints.*;

public class AuthDto {

    public record LoginRequest(
        @NotBlank String username,
        @NotBlank String password
    ) {}

    public record RegistroRequest(
        @NotBlank @Size(min = 3) String username,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6) String password
    ) {}

    public record AuthRespuesta(String token, String username, String mensaje) {}
    public record MensajeRespuesta(String mensaje, boolean exito) {}
}