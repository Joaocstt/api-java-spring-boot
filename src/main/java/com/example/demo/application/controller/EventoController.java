package com.example.demo.application.controller;

import com.example.demo.application.dto.request.EventoCreateRequestDTO;
import com.example.demo.application.dto.response.ApiResponse;
import com.example.demo.application.dto.response.EventoResponseDTO;
import com.example.demo.domain.service.CriarEventoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final CriarEventoService criarEventoService;

    public EventoController(CriarEventoService criarEventoService) {
        this.criarEventoService = criarEventoService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EventoResponseDTO>> criar(@Valid @RequestBody EventoCreateRequestDTO dto) {
        EventoResponseDTO response = criarEventoService.executar(dto);

        return ResponseEntity.status(HttpStatus.CREATED.value())
                .body(ApiResponse.ok(HttpStatus.CREATED.value(), "Evento criado com sucesso", response));
    }

    @GetMapping("/api/eventos")
    public ResponseEntity<ApiResponse<List<EventoResponseDTO>>> listarTodosEventos() {
        var lista = criarEventoService.listarEventos();

        var body = ApiResponse.ok(HttpStatus.OK.value(), "Listagem de eventos retornadas com sucesso", lista);

        return ResponseEntity.ok(body);
    }

}
