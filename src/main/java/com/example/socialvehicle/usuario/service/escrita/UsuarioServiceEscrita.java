package com.example.socialvehicle.usuario.service.escrita;

import com.example.socialvehicle.convite.dto.response.ConviteResponse;
import com.example.socialvehicle.convite.service.escrita.ConviteServiceEscrita;
import com.example.socialvehicle.convite.service.leitura.ConviteServiceLeitura;
import com.example.socialvehicle.usuario.dto.request.AlterarSenhaRequest;
import com.example.socialvehicle.usuario.dto.request.UsuarioRequest;
import com.example.socialvehicle.usuario.mapper.UsuarioMapper;
import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional
public class UsuarioServiceEscrita {

    // Injeção de dependência
    private final UsuarioRepository usuarioRepository;
    private final ConviteServiceLeitura conviteServiceLeitura;
    private final ConviteServiceEscrita conviteServiceEscrita;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UsuarioMapper mapper;

    // Métodos
    public void saveUsuario(UsuarioRequest usuarioRequest, String token) {

        // Busca o convite. Se o token for inválido, expirado ou usado o código estoura.
        ConviteResponse convite = conviteServiceLeitura.buscaConviteToken(token);
        // Valida o e-mail digitado no cadastro
        if (!convite.getEmailConvidado().equalsIgnoreCase(usuarioRequest.getEmail())) {
            throw new RuntimeException("Este convite não foi emitido para o e-mail informado.");
        }

        if (usuarioRepository.existsByEmail(usuarioRequest.getEmail())){
            throw new RuntimeException("Email já cadastrado");
        }

        if (usuarioRepository.existsByUsername(usuarioRequest.getUsername())){
            throw new RuntimeException("Username em uso...");
        }

        // Cria e salva o usuário
        Usuario usuario = mapper.toEntity(usuarioRequest);
        usuario.setSenhaHash(passwordEncoder.encode(usuario.getSenhaHash()));
        usuarioRepository.save(usuario);

        // Seta convite como utilizado
        conviteServiceEscrita.marcarComoUtilizado(convite.getId());
    }

    // ROTA INTERNA
    public void criarUsuarioInterno(UsuarioRequest usuarioRequest){
        Usuario usuario = mapper.toEntity(usuarioRequest);
        usuario.setSenhaHash(passwordEncoder.encode(usuario.getSenhaHash()));
        usuarioRepository.save(usuario);
    }

    public void updateUsuario(Long id, UsuarioRequest update){

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!usuario.getEmail().equals(update.getEmail())){
            if (usuarioRepository.existsByEmail(update.getEmail())){
                throw new RuntimeException("Email já cadastrado");
            }
            usuario.setEmail(update.getEmail());
        }
        if (!usuario.getUsername().equals(update.getUsername())){
            if (usuarioRepository.existsByUsername(update.getUsername())){
                throw new RuntimeException("Username já cadastrado");
            }
            usuario.setUsername(update.getUsername());
        }

        usuario.setNome(update.getNome());
        usuario.setSobrenome(update.getSobrenome());
        usuario.setFotoURL(update.getFotoURL());
        usuarioRepository.save(usuario);
    }

    public void alterarSenha(Long id, AlterarSenhaRequest alterarSenhaRequest){

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(alterarSenhaRequest.getSenhaAtual(), usuario.getSenhaHash())) {
            throw new RuntimeException("Senha atual incorreta");
        }

        usuario.setSenhaHash(passwordEncoder.encode(alterarSenhaRequest.getNovaSenha()));
        usuarioRepository.save(usuario);

    }

    public void deleteUsuario(Long id){
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario não encontrado");
        }
        usuarioRepository.deleteById(id);
    }

}
