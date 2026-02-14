package com.example.demo.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record EventoCreateRequestDTO(
        @NotBlank(message = "Título é obrigatório")
        String titulo,

        String descricao,

        @NotNull(message = "Data do evento é obrigatória")
        LocalDateTime dataEvento,

        @NotNull(message = "usuario_id é obrigatório")
        @JsonProperty("usuario_id")
        Long usuarioId
) {}
