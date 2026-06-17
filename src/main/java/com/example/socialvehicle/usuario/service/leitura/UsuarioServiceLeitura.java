package com.example.socialvehicle.usuario.service.leitura;

import com.example.socialvehicle.usuario.dto.response.UsuarioResponse;
import com.example.socialvehicle.usuario.mapper.UsuarioMapper;
import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class UsuarioServiceLeitura {

    // Injeção de dependência
    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper mapper;

    // Métodos
    public Page<UsuarioResponse> findAll(Pageable pageable){
        return usuarioRepository.findAll(pageable)
                .map(mapper::toResponse);
    }

    public UsuarioResponse findById(Long id){
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return mapper.toResponse(usuario);
    }

    public UsuarioResponse findByEmail(String email){
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email não encontrado"));
        return mapper.toResponse(usuario);

    }

    // Uso interno
    public Usuario findEntityByEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o e-mail: " + email));
    }

    public UsuarioResponse findByUsername(String username){
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Username não encontrado"));
        return mapper.toResponse(usuario);
    }

    public Page<UsuarioResponse> findByName(String nome, Pageable pageable){
        return usuarioRepository.findByNomeContainingIgnoreCase(nome, pageable)
                .map(mapper::toResponse);
    }
}
