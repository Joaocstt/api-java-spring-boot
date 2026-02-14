package com.example.demo.application.mapper;

import com.example.demo.application.dto.response.EnderecoResponseDTO;
import com.example.demo.application.dto.response.UsuarioResponseDTO;
import com.example.demo.domain.entity.Endereco;
import com.example.demo.domain.entity.Usuario;

public class UsuarioMapper {

    private UsuarioMapper() {}

    public static UsuarioResponseDTO toResponse(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getSobrenome(),
                usuario.getEmail(),
                toEnderecoResponse(usuario.getEndereco()),
                usuario.getCreatedAt() 
        );
    }

    private static EnderecoResponseDTO toEnderecoResponse(Endereco endereco) {
        if (endereco == null) return null;

        return new EnderecoResponseDTO(
                endereco.getId(),
                endereco.getCep(),
                endereco.getLogradouro(),
                endereco.getNumero(),
                endereco.getComplemento(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getEstado()
        );
    }
}
