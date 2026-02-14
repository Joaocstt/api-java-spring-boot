package com.example.demo.domain.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private String nome;
    private String sobrenome;
    private String email;
    private String senha;

    
    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private Endereco endereco;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Evento> eventos = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime createdAt;

    // getters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getSobrenome() { return sobrenome; }
    public String getEmail() { return email; }
    public Endereco getEndereco() { return endereco; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setNome(String nome) { this.nome = nome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }
    public void setEmail(String email) { this.email = email; }
    public void setSenha(String senha) { this.senha = senha; }

    public void setEndereco(Endereco endereco) {this.endereco = endereco;}

    public List<Evento> getEventos() { return eventos; }

    public void addEvento(Evento evento) {
        eventos.add(evento);
        evento.setUsuario(this);
    }

    public void removeEvento(Evento evento) {
        eventos.remove(evento);
        evento.setUsuario(null);
    }

}
