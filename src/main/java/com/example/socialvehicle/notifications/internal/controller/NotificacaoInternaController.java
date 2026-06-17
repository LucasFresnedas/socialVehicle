package com.example.socialvehicle.notifications.internal.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.notifications.internal.dto.response.NotificacaoInternaResponse;
import com.example.socialvehicle.notifications.internal.service.escrita.NotificacaoInternaEscrita;
import com.example.socialvehicle.notifications.internal.service.leitura.NotificacaoInternaLeitura;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/notificacao")
public class NotificacaoInternaController {

    // Injeção de dependência
    private final NotificacaoInternaEscrita notificacaoInternaEscrita;
    private final NotificacaoInternaLeitura notificacaoInternaLeitura;

    // -- ESCRITA --

    @PatchMapping("/{notificacaoId}/lida")
    public ResponseEntity<Void> marcarComoLida(
            @PathVariable Long notificacaoId,
            @CurrentUserEmail String email)
    {
        notificacaoInternaEscrita.marcarComoLida(notificacaoId, email);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/limpar")
    public ResponseEntity<Void> marcarTodasComoLidas(@CurrentUserEmail String email) {
        notificacaoInternaEscrita.marcarTodasComoLidas(email);
        return ResponseEntity.noContent().build();
    }

    // -- LEITURA --

    @GetMapping
    public ResponseEntity<Page<NotificacaoInternaResponse>> listarNotificacoes(
            @CurrentUserEmail String email,
            @PageableDefault(page = 0, size = 10, sort = "dataNotificacao") Pageable pageable)
    {
        Page<NotificacaoInternaResponse>
                notificacoes = notificacaoInternaLeitura.listarNotificacoes(email, pageable);
        return ResponseEntity.ok(notificacoes);
    }

    @GetMapping("/{notificacaoId}")
    public ResponseEntity<NotificacaoInternaResponse> listarNotificacaoUnica(
            @PathVariable Long notificacaoId,
            @CurrentUserEmail String email)
    {
        return ResponseEntity.ok(notificacaoInternaLeitura.listarNotificacaoUnica(notificacaoId, email));
    }

}
