package com.pabloeleuterio.personalfinance.usuario;

import com.pabloeleuterio.personalfinance.usuario.dto.CadastroUsuarioRequest;
import com.pabloeleuterio.personalfinance.usuario.dto.LoginUsuarioRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Usuários", description = "Operações de cadastro e autenticação de usuários")
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @Operation(summary = "Cadastrar usuário", description = "Realiza o cadastro de um novo usuário no sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuário cadastrado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de cadastro inválidos"),
            @ApiResponse(responseCode = "409", description = "E-mail ou telefone já cadastrado")
    })
    @PostMapping
    public ResponseEntity<Void> cadastrar(@Valid @RequestBody CadastroUsuarioRequest dados){
        usuarioService.cadastrar(dados);

        return ResponseEntity.status(201).build();
    }

    @Operation(summary = "Autenticar usuário", description = "Realiza a autenticação do usuário no sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Login realizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de login inválidos"),
            @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    })
    @PostMapping("/login")
    public ResponseEntity<Void> login(@Valid @RequestBody LoginUsuarioRequest dados){
        usuarioService.login(dados);

        return ResponseEntity.noContent().build();
    }
}
