package com.example.socialvehicle.post.post.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.post.post.dto.request.PostRequest;
import com.example.socialvehicle.post.post.dto.response.PostResponse;
import com.example.socialvehicle.post.post.service.escrita.PostServiceEscrita;
import com.example.socialvehicle.post.post.service.leitura.PostServiceLeitura;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/post")
public class PostController {

    // Injeção de dependências
    private final PostServiceEscrita postServiceEscrita;
    private final PostServiceLeitura postServiceLeitura;

    // -- ESCRITA --
    @PostMapping
    public ResponseEntity<Void> savePost(@RequestBody @Valid PostRequest postRequest,
                                          @CurrentUserEmail String email){
        postServiceEscrita.savePost(email, postRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{postId}")
    public ResponseEntity<Void> updatePost(
            @PathVariable Long postId,
            @RequestBody @Valid PostRequest postRequest,
            @CurrentUserEmail String email){
        postServiceEscrita.updatePost(postId,postRequest, email);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> deletePost(
            @PathVariable Long postId,
            @CurrentUserEmail String email){
        postServiceEscrita.deletePost(postId, email);
        return ResponseEntity.noContent().build();
    }

    // -- LEITURA --
    @GetMapping
    public ResponseEntity<Page<PostResponse>> listarPosts(
            @PageableDefault(page = 0, size = 10, sort = "dataPublicacao") Pageable pageable){
        Page<PostResponse> posts = postServiceLeitura.listarPosts(pageable);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Page<PostResponse>> listarPostsUsuario(
            @PathVariable Long usuarioId,
            @PageableDefault(page = 0, size = 10, sort = "dataPublicacao") Pageable pageable){
        Page<PostResponse> posts = postServiceLeitura.listarPostsByUser(usuarioId, pageable);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostResponse> listarPostUnico(@PathVariable Long postId){
        return ResponseEntity.ok(postServiceLeitura.listarPostUnico(postId));
    }

}
