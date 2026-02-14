package com.example.demo.application.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.application.dto.request.UsuarioCreateRequestDTO;
import com.example.demo.application.dto.response.ApiResponse;
import com.example.demo.application.dto.response.UsuarioResponseDTO;
import com.example.demo.domain.service.CriarUsuarioService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("api/usuarios")
public class UsuarioController {

        private final CriarUsuarioService criarUsuarioService;

        public UsuarioController(CriarUsuarioService criarUsuarioService) {
            this.criarUsuarioService = criarUsuarioService;
        }

        @PostMapping
        public ResponseEntity<ApiResponse<UsuarioResponseDTO>> criar(@Valid @RequestBody UsuarioCreateRequestDTO dto) {
            UsuarioResponseDTO response = criarUsuarioService.executar(dto);

            ApiResponse<UsuarioResponseDTO> bodyJson = ApiResponse.ok(HttpStatus.CREATED.value(), "Usuário cadastrado com sucesso", response);

            return ResponseEntity.status(HttpStatus.CREATED).body(bodyJson);
        }


        @GetMapping({ "", "/" })
        public ResponseEntity<ApiResponse<Void>> apiStatus() {

            ApiResponse<Void> body =
                    ApiResponse.ok(HttpStatus.OK.value(), "API ONLINE", null);

            return ResponseEntity.ok(body);
        }


}