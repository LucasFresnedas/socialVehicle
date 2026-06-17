package com.example.socialvehicle.post.post.service.escrita;

import com.example.socialvehicle.post.post.dto.request.PostRequest;
import com.example.socialvehicle.post.post.mapper.PostMapper;
import com.example.socialvehicle.post.post.model.Post;
import com.example.socialvehicle.post.post.repository.PostRepository;
import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.service.leitura.UsuarioServiceLeitura;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class PostServiceEscrita {

    // Injeção de dependências
    private final PostRepository postRepository;
    private final PostMapper mapper;
    private final UsuarioServiceLeitura usuarioServiceLeitura;

    // Métodos

    public void savePost(String email, PostRequest postRequest){

        // Busca o usuário
        Usuario usuario = usuarioServiceLeitura.findEntityByEmail(email);

        // Monta o objeto
        Post post = mapper.toEntity(postRequest);
        post.setUsuario(usuario);
        post.setDataPublicacao(LocalDateTime.now());

        // Save
        postRepository.save(post);
    }

    public void updatePost(Long postId, PostRequest postRequest, String email){

        // Busca o post
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));

        // Validação
        if (!post.getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Update
        post.setDescricao(postRequest.getDescricao());
        post.setMidiaURL(postRequest.getMidiaURL());
        postRepository.save(post);
    }

    public void deletePost(Long postId, String email){

        // Busca o post
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));

        // Validação
        if (!post.getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Executa a ação
        postRepository.delete(post);
    }

}
