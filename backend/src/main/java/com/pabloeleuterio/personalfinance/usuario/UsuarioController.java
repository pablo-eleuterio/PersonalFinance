package com.pabloeleuterio.personalfinance.usuario;

import com.pabloeleuterio.personalfinance.usuario.dto.CadastroUsuarioRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Void> cadastrar(@Valid @RequestBody CadastroUsuarioRequest dados){
        usuarioService.cadastrar(dados);

        return ResponseEntity.status(201).build();
    }
}
