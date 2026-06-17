package com.example.socialvehicle.post.post.service.leitura;

import com.example.socialvehicle.post.post.dto.response.PostResponse;
import com.example.socialvehicle.post.post.mapper.PostMapper;
import com.example.socialvehicle.post.post.model.Post;
import com.example.socialvehicle.post.post.repository.PostRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class PostServiceLeitura {

    // Injeção de dependência
    private final PostRepository postRepository;
    private final PostMapper mapper;

    // Métodos

    public Page<PostResponse> listarPosts(Pageable pageable){
        return postRepository.findAllCustom(pageable).map(mapper::toResponse);
    }

    public Page<PostResponse> listarPostsByUser(Long usuarioId, Pageable pageable){
        return postRepository.findByUsuarioId(usuarioId, pageable).map(mapper::toResponse);
    }

    public PostResponse listarPostUnico(Long postId){
        return mapper.toResponse(postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Ação inválida")));
    }

    // Uso interno
    public Post listarPostUnicoInterno(Long postId){
        return postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));
    }

}
