package com.pabloeleuterio.personalfinance.usuario;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name =  "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "email", unique = true , length = 150)
    private String email;

    @Column(name = "telefone", unique = true, length = 20)
    private String telefone;

    @Column(name = "senha", nullable = false, length = 255)
    private String senha;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Usuario(){};
    public Usuario(String nome, String email, String telefone, String senha){
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.senha = senha;
    }

    public Long getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    public String getTelefone(){
        return telefone;
    }

    public String getSenha(){
        return senha;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
