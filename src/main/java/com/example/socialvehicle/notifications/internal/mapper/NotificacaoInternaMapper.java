package com.example.socialvehicle.notifications.internal.mapper;

import com.example.socialvehicle.notifications.internal.dto.response.NotificacaoInternaResponse;
import com.example.socialvehicle.notifications.internal.model.NotificacaoInterna;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface NotificacaoInternaMapper {

    // (Comentario -> Usuario)
    @Mapping(source = "remetente.id", target = "remetenteId")
    @Mapping(source = "destinatario.id", target = "destinatarioId")
    @Mapping(source = "post.id", target = "postId")
    @Mapping(source = "remetente.username", target = "remetenteUsername")
    @Mapping(source = "remetente.fotoURL", target = "remetenteFotoURL")
    NotificacaoInternaResponse toResponse(NotificacaoInterna notificacao);
}
