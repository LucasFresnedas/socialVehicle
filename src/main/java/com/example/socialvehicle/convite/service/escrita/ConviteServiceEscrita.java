package com.example.socialvehicle.convite.service.escrita;
import com.example.socialvehicle.convite.dto.request.ConviteRequest;
import com.example.socialvehicle.convite.model.Convite;
import com.example.socialvehicle.convite.repository.ConviteRepository;
import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.repository.UsuarioRepository;
import com.example.socialvehicle.usuario.service.leitura.UsuarioServiceLeitura;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class ConviteServiceEscrita {

    private final ConviteRepository conviteRepository;
    private final UsuarioServiceLeitura usuarioServiceLeitura;

    public void saveConvite(ConviteRequest conviteRequest, String emailLogado){

        // Busca o usuario
        Usuario usuario = usuarioServiceLeitura.findEntityByEmail(emailLogado);

        // Cria um novo convite
        Convite convite = new Convite();

        // Define atributos
        convite.setUsuario(usuario);
        convite.setToken(java.util.UUID.randomUUID().toString());
        convite.setEmailConvidado(conviteRequest.getEmailConvidado());
        convite.setUtilizado(false);
        convite.setExpiracao(LocalDateTime.now().plusMinutes(40));

        // Salva no banco
        conviteRepository.save(convite);

    }

    public void deleteConvite(Long id, String emailLogado){
        Convite convite = conviteRepository.findByIdAndUsuarioEmail(id, emailLogado)
                .orElseThrow(() -> new RuntimeException("Convite não encontrado."));
        conviteRepository.delete(convite);
    }

    public void marcarComoUtilizado(Long id) {
        Convite convite = conviteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Convite não encontrado"));
        convite.setUtilizado(true);
        conviteRepository.save(convite);
    }

}
