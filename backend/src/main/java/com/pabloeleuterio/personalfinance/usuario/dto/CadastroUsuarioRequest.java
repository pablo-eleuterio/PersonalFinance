package com.pabloeleuterio.personalfinance.usuario.dto;

import jakarta.validation.constraints.NotBlank;


public record CadastroUsuarioRequest(
        @NotBlank String nome,
        @NotBlank String contato,
        @NotBlank String senha
) {
}
