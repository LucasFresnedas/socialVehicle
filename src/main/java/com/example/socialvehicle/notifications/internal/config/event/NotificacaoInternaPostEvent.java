package com.example.socialvehicle.notifications.internal.config.event;

import com.example.socialvehicle.notifications.internal.model.NotificacaoInterna;
import com.example.socialvehicle.post.post.model.Post;
import com.example.socialvehicle.usuario.model.Usuario;
import lombok.Getter;

@Getter
public class NotificacaoInternaPostEvent {

    private final Long remetenteId;
    private final Long destinatarioId;
    private final Long postId;
    private final NotificacaoInterna.Tipo tipoNotificacao;

    public NotificacaoInternaPostEvent(Usuario remetente, Usuario destinatario, Post post, NotificacaoInterna.Tipo tipoNotificacao) {

        // Se o remetente ou post for nulo (notificação do sistema), o ID fica nulo com segurança
        this.remetenteId = (remetente != null) ? remetente.getId() : null;
        this.postId = (post != null) ? post.getId() : null;

        // Pegamos o ID do dono do post na Thread Principal com segurança
        this.destinatarioId = destinatario.getId();
        this.tipoNotificacao = tipoNotificacao;
    }

}
