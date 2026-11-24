package com.pabloeleuterio.personalfinance.usuario.dto;
import jakarta.validation.constraints.NotBlank;


public record LoginUsuarioRequest(
        @NotBlank String contato,
        @NotBlank String senha
) {
}
