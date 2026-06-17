package com.example.socialvehicle.post.curtida.service;

import com.example.socialvehicle.notifications.internal.config.event.NotificacaoInternaPostEvent;
import com.example.socialvehicle.notifications.internal.model.NotificacaoInterna;
import com.example.socialvehicle.post.curtida.dto.response.CurtidaResponse;
import com.example.socialvehicle.post.curtida.mapper.CurtidaMapper;
import com.example.socialvehicle.post.curtida.model.Curtida;
import com.example.socialvehicle.post.curtida.repository.CurtidaRepository;
import com.example.socialvehicle.post.post.model.Post;
import com.example.socialvehicle.post.post.service.leitura.PostServiceLeitura;
import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.service.leitura.UsuarioServiceLeitura;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@AllArgsConstructor
@Transactional
public class CurtidaService {

    // Injeção de dependências
    private final CurtidaRepository curtidaRepository;
    private final CurtidaMapper mapper;
    private final UsuarioServiceLeitura usuarioServiceLeitura;
    private final PostServiceLeitura postServiceLeitura;
    private final ApplicationEventPublisher eventPublisher;

    // -- ESCRITA --

    public void toggleCurtida(Long postId, String email) {

        // Verifica se a curtida
        Optional<Curtida> curtidaExistente = curtidaRepository.findByCurtidorEmailAndPostId(email, postId);

        if (curtidaExistente.isPresent()) {
            // retira em caso de pressionar novamente
            curtidaRepository.delete(curtidaExistente.get());
        } else {
            // Se não existe, cria
            Usuario usuario = usuarioServiceLeitura.findEntityByEmail(email);
            Post post = postServiceLeitura.listarPostUnicoInterno(postId);

            Curtida novaCurtida = new Curtida();
            novaCurtida.setCurtidor(usuario);
            novaCurtida.setPost(post);
            novaCurtida.setDataCurtida(LocalDateTime.now());

            curtidaRepository.save(novaCurtida);

            // ----- NOTIFICAÇÃO -----
            eventPublisher.publishEvent(new NotificacaoInternaPostEvent(
                    usuario,
                    post.getUsuario(),
                    post,
                    NotificacaoInterna.Tipo.CURTIDA
            ));
        }
    }

    // -- LEITURA --
    @Transactional(readOnly = true)
    public Page<CurtidaResponse> listarCurtidasPorPost(Long postId, Pageable pageable){
        return curtidaRepository.findByPostId(postId, pageable).map(mapper::toResponse);
    }

}
