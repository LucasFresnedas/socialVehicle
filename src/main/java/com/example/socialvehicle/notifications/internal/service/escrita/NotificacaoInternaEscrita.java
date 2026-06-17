package com.example.socialvehicle.notifications.internal.service.escrita;

import com.example.socialvehicle.notifications.internal.model.NotificacaoInterna;
import com.example.socialvehicle.notifications.internal.repository.NotificacaoInternaRepository;
import com.example.socialvehicle.post.post.model.Post;
import com.example.socialvehicle.usuario.model.Usuario;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class NotificacaoInternaEscrita {

    // Injeção de dependência
    private final NotificacaoInternaRepository notificacaoInternaRepository;

    public void saveNotificacao(Usuario remetente,
                                Usuario destinatario,
                                Post post,
                                NotificacaoInterna.Tipo tipoNotificacao) {

        // Monta o objeto
        NotificacaoInterna notificacaoInterna = new NotificacaoInterna();
        notificacaoInterna.setRemetente(remetente);
        notificacaoInterna.setDestinatario(destinatario);
        notificacaoInterna.setPost(post);
        notificacaoInterna.setTipoNotificacao(tipoNotificacao);
        notificacaoInterna.setDataNotificacao(LocalDateTime.now());

        // Garante um nome padrão
        String usernameRemetente = (remetente != null) ? remetente.getUsername() : "SocialVehicle";

        // Define a descrição
        String descricao;
        if (NotificacaoInterna.Tipo.CURTIDA.equals(tipoNotificacao)) {
            descricao = usernameRemetente + " curtiu seu post.";
        } else {
            descricao = usernameRemetente + " comentou no seu post.";
        }

        // Salva a descrição
        notificacaoInterna.setDescricao(descricao);

        // Executa a ação
        notificacaoInternaRepository.save(notificacaoInterna);
    }

    public void marcarComoLida(Long notificacaoId, String emailUsuarioLogado) {

        // Busca a notificação
        NotificacaoInterna notificacao = notificacaoInternaRepository.findById(notificacaoId)
                .orElseThrow(() -> new RuntimeException("Ação inválida")); // Mantendo o padrão genérico de segurança

        // Validação
        if (!notificacao.getDestinatario().getEmail().equals(emailUsuarioLogado)) {
            throw new RuntimeException("Ação inválida");
        }

        // Executa a ação
        notificacao.setLida(true);
    }

    public void marcarTodasComoLidas(String emailUsuarioLogado) {
        notificacaoInternaRepository.marcarTodasComoLidas(emailUsuarioLogado);
    }

}
