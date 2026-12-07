package com.pabloeleuterio.personalfinance.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> tratarCampoInvalido(MethodArgumentNotValidException ex){
        var erro = ex.getBindingResult().getFieldError();

        if(erro == null){
            return ResponseEntity.badRequest().body("Dados inválidos");
        }

        var campo = erro.getField();
        var mensagem = erro.getDefaultMessage();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(campo+ ": " + mensagem);
    }

    @ExceptionHandler(CredenciaisInvalidasException.class)
    public ResponseEntity<String> credenciaisInvalidas(CredenciaisInvalidasException ex){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ex.getMessage());
    }

    @ExceptionHandler(ContatoInvalidoException.class)
    public ResponseEntity<String> contatoInvalido(ContatoInvalidoException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(ContatoJaCadastradoException.class)
    public ResponseEntity<String> contatoCadastrado(ContatoJaCadastradoException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }
}


