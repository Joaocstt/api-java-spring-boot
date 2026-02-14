package com.example.demo.domain.service;

import com.example.demo.application.dto.request.EventoCreateRequestDTO;
import com.example.demo.application.dto.response.EventoResponseDTO;
import com.example.demo.application.mapper.EventoMapper;
import com.example.demo.domain.entity.Evento;
import com.example.demo.domain.entity.Usuario;
import com.example.demo.domain.exception.BusinessException;
import com.example.demo.infra.repository.EventoRepository;
import com.example.demo.infra.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CriarEventoService {
    private final EventoRepository eventoRepository;
    private final UsuarioRepository usuarioRepository;

    public CriarEventoService(EventoRepository eventoRepository, UsuarioRepository usuarioRepository) {
        this.eventoRepository = eventoRepository;
        this.usuarioRepository = usuarioRepository;
    }


    @Transactional
    public EventoResponseDTO executar(EventoCreateRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.usuarioId())
                        .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        Evento evento = new Evento();

        evento.setTitulo(dto.titulo());
        evento.setDescricao(dto.descricao());
        evento.setDataEvento(dto.dataEvento());
        evento.setUsuario(usuario);

        Evento salvo = eventoRepository.save(evento);

        return EventoMapper.toResponse(salvo);

    }

    @Transactional
    public List<EventoResponseDTO> listarEventos() {
        return eventoRepository.findAll()
                .stream()
                .map(EventoMapper::toResponse).toList();
    }
}
