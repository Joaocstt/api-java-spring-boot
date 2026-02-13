package com.example.demo.application.dto.response;

import java.time.LocalDateTime;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String sobrenome,
        String email,
        EnderecoResponseDTO endereco,
        LocalDateTime createdAt
) {}
