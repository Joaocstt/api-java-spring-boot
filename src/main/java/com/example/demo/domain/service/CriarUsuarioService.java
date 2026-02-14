package com.example.demo.domain.service;

import com.example.demo.application.dto.request.UsuarioCreateRequestDTO;
import com.example.demo.application.dto.response.UsuarioResponseDTO;
import com.example.demo.application.mapper.UsuarioMapper;
import com.example.demo.domain.entity.Endereco;
import com.example.demo.domain.entity.Usuario;
import com.example.demo.domain.exception.BusinessException;
import com.example.demo.infra.repository.UsuarioRepository;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CriarUsuarioService {
    private final UsuarioRepository usuarioRepository;

    public CriarUsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public UsuarioResponseDTO executar(UsuarioCreateRequestDTO dto) {
        if (this.usuarioRepository.existsByEmail(dto.email())){
            throw new BusinessException("Email já cadastrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setSobrenome(dto.sobrenome());
        usuario.setEmail(dto.email());
        usuario.setSenha(dto.senha());

        if (dto.endereco() != null) {
            Endereco endereco = new Endereco();
            endereco.setCep(dto.endereco().cep());
            endereco.setLogradouro(dto.endereco().logradouro());
            endereco.setNumero(dto.endereco().numero());
            endereco.setComplemento(dto.endereco().complemento());
            endereco.setBairro(dto.endereco().bairro());
            endereco.setCidade(dto.endereco().cidade());
            endereco.setEstado(dto.endereco().estado());

            endereco.setUsuario(usuario);
            usuario.setEndereco(endereco);
        }

        Usuario salvo = usuarioRepository.save(usuario);

        return UsuarioMapper.toResponse(salvo);
    }


}
