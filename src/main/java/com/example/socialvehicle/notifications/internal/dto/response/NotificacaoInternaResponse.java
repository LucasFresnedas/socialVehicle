package com.example.socialvehicle.notifications.internal.dto.response;

import com.example.socialvehicle.notifications.internal.model.NotificacaoInterna;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class NotificacaoInternaResponse {

    // Dados da notificação
    private Long id;
    private Long remetenteId;
    private Long destinatarioId;
    private Long postId;
    private NotificacaoInterna.Tipo tipoNotificacao;
    private String descricao;
    private Boolean lida;
    private LocalDateTime dataNotificacao;

    // Dados dos usuários
    private String remetenteUsername;
    private String remetenteFotoURL;



}
