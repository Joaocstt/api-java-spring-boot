package com.example.demo.application.mapper;

import com.example.demo.application.dto.response.EventoResponseDTO;
import com.example.demo.domain.entity.Evento;

public class EventoMapper {

    private EventoMapper() {}

    public static EventoResponseDTO toResponse(Evento e) {
        return new EventoResponseDTO(
                e.getId(),
                e.getTitulo(),
                e.getDescricao(),
                e.getDataEvento()
        );
    }
}
