package com.example.demo.application.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioCreateRequestDTO(
        @NotBlank String nome,
        @NotBlank String sobrenome,
        @Email @NotBlank String email,
        @NotBlank String senha,
        @Valid EnderecoRequestDTO endereco
) {}
