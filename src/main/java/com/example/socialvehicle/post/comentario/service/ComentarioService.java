package com.example.socialvehicle.post.comentario.service;

import com.example.socialvehicle.notifications.internal.config.event.NotificacaoInternaPostEvent;
import com.example.socialvehicle.notifications.internal.model.NotificacaoInterna;
import com.example.socialvehicle.post.comentario.dto.request.ComentarioRequest;
import com.example.socialvehicle.post.comentario.dto.response.ComentarioResponse;
import com.example.socialvehicle.post.comentario.mapper.ComentarioMapper;
import com.example.socialvehicle.post.comentario.model.Comentario;
import com.example.socialvehicle.post.comentario.repository.ComentarioRepository;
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

@Service
@AllArgsConstructor
@Transactional
public class ComentarioService {

    // Injeção de dependência
    private final ComentarioRepository comentarioRepository;
    private final ComentarioMapper mapper;
    private final UsuarioServiceLeitura usuarioServiceLeitura;
    private final PostServiceLeitura postServiceLeitura;
    private final ApplicationEventPublisher eventPublisher;

    // -- ESCRITA --

    public void saveComentario(Long postId, String email, ComentarioRequest comentarioRequest){

        // Busca usuário e post
        Usuario usuario = usuarioServiceLeitura.findEntityByEmail(email);
        Post post = postServiceLeitura.listarPostUnicoInterno(postId);

        // Monta o objeto
        Comentario comentario = mapper.toEntity(comentarioRequest);
        comentario.setPost(post);
        comentario.setComentador(usuario);
        comentario.setDataComentario(LocalDateTime.now());

        // Salva
        comentarioRepository.save(comentario);

        // ----- NOTIFICAÇÃO -----
        eventPublisher.publishEvent(new NotificacaoInternaPostEvent(
                usuario,
                post.getUsuario(),
                post,
                NotificacaoInterna.Tipo.COMENTARIO
        ));

    }

    public void deleteComentario(Long comentarioId, String email){

        // Busca o comentário
        Comentario comentario = comentarioRepository.findById(comentarioId)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));

        // Validações
        boolean isAutorDoComentario = comentario.getComentador().getEmail().equals(email);
        boolean isDonoDoPost = comentario.getPost().getUsuario().getEmail().equals(email);

        if (!isAutorDoComentario && !isDonoDoPost){
            throw new RuntimeException("Ação inválida");
        }

        // Executa a ação
        comentarioRepository.delete(comentario);

    }

    // -- LEITURA --

    @Transactional(readOnly = true)
    public Page<ComentarioResponse> listarComentariosPost(Long postId, Pageable pageable){
        return comentarioRepository.findByPostId(postId, pageable).map(mapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ComentarioResponse listarUnicoComentario(Long comentarioId){
        return mapper.toResponse(comentarioRepository.findById(comentarioId)
                .orElseThrow(() -> new RuntimeException("Ação inválida")));
    }

}
