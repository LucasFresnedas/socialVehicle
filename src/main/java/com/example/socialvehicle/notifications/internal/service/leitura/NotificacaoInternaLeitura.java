package com.example.socialvehicle.notifications.internal.service.leitura;


import com.example.socialvehicle.notifications.internal.dto.response.NotificacaoInternaResponse;
import com.example.socialvehicle.notifications.internal.mapper.NotificacaoInternaMapper;
import com.example.socialvehicle.notifications.internal.model.NotificacaoInterna;
import com.example.socialvehicle.notifications.internal.repository.NotificacaoInternaRepository;
import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.service.leitura.UsuarioServiceLeitura;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class NotificacaoInternaLeitura {

    // Injeção de dependência
    private final NotificacaoInternaRepository notificacaoInternaRepository;
    private final NotificacaoInternaMapper mapper;
    private final UsuarioServiceLeitura usuarioServiceLeitura;

    public Page<NotificacaoInternaResponse> listarNotificacoes(String email, Pageable pageable){
        Usuario usuario = usuarioServiceLeitura.findEntityByEmail(email);
        return notificacaoInternaRepository.findByDestinatarioId(usuario.getId(), pageable).map(mapper::toResponse);
    }

    public NotificacaoInternaResponse listarNotificacaoUnica(Long notificacaoId, String email){

        // Busca a notificação
        NotificacaoInterna notificacaoInterna = notificacaoInternaRepository.findById(notificacaoId)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));

        // Validação
        if (!notificacaoInterna.getDestinatario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        return mapper.toResponse(notificacaoInterna);
    }


}
