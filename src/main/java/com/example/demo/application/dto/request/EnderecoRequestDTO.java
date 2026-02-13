package com.example.demo.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record EnderecoRequestDTO(
        @NotBlank String cep,
        @NotBlank String logradouro,
        @NotBlank String numero,
        String complemento,
        @NotBlank String bairro,
        @NotBlank String cidade,
        @NotBlank String estado
) {}
