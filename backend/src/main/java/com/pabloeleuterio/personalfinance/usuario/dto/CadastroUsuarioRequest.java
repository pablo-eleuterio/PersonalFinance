package com.pabloeleuterio.personalfinance.usuario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public record CadastroUsuarioRequest(
        @NotBlank String nome,
        @NotBlank String contato,
        @NotBlank String senha
) {
}
