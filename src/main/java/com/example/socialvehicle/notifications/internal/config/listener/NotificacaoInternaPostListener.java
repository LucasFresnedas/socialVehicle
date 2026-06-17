package com.example.socialvehicle.notifications.internal.config.listener;

import com.example.socialvehicle.notifications.internal.config.event.NotificacaoInternaPostEvent;
import com.example.socialvehicle.notifications.internal.service.escrita.NotificacaoInternaEscrita;
import com.example.socialvehicle.post.post.model.Post;
import com.example.socialvehicle.post.post.repository.PostRepository;
import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@AllArgsConstructor
public class NotificacaoInternaPostListener {

    private final NotificacaoInternaEscrita notificacaoInternaEscrita;
    private final UsuarioRepository usuarioRepository;
    private final PostRepository postRepository;

    @Async
    @EventListener
    @Transactional
    public void handleNotificacaoPostEvent(NotificacaoInternaPostEvent event) {

        // Validação usando IDs
        if (event.getRemetenteId() != null && event.getRemetenteId().equals(event.getDestinatarioId())) {
            return; // Evita que o usuário receba notificação de uma interação dele mesmo
        }

        // BUSCA SEGURA: Carrega os objetos específicos para o contexto desta nova Thread
        Usuario remetente = null;
        Post post = null;

        if (event.getRemetenteId() != null) {
            remetente = usuarioRepository.findById(event.getRemetenteId()).orElse(null);
        }

        if (event.getPostId() != null){
            post = postRepository.findById(event.getPostId()).orElse(null);
        }

        Usuario destinatario = usuarioRepository.findById(event.getDestinatarioId())
                .orElseThrow(() -> new RuntimeException("Destinatário não encontrado"));


        // Envia as entidades limpas para a service salvar
        notificacaoInternaEscrita.saveNotificacao(
                remetente,
                destinatario,
                post,
                event.getTipoNotificacao()
        );
    }

}
