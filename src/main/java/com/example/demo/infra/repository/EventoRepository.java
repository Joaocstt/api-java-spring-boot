package com.example.demo.infra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.domain.entity.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long>{
    List<Evento> findByUsuarioId(Long usuarioId);   
}
