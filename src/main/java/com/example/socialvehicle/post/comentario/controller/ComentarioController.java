package com.example.socialvehicle.post.comentario.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.post.comentario.dto.request.ComentarioRequest;
import com.example.socialvehicle.post.comentario.dto.response.ComentarioResponse;
import com.example.socialvehicle.post.comentario.service.ComentarioService;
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
@RequestMapping("/comentario")
public class ComentarioController {

    // Injeção de dependência
    private final ComentarioService comentarioService;

    // -- ESCRITA --

    @PostMapping("/post/{postId}")
    public ResponseEntity<Void> criarComentario(
            @PathVariable Long postId,
            @CurrentUserEmail String email,
            @RequestBody @Valid ComentarioRequest comentarioRequest){
        comentarioService.saveComentario(postId, email, comentarioRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{comentarioId}")
    public ResponseEntity<Void> deleteComentario(
            @PathVariable Long comentarioId,
            @CurrentUserEmail String email){
        comentarioService.deleteComentario(comentarioId, email);
        return ResponseEntity.noContent().build();
    }

    // -- LEITURA --
    @GetMapping("/post/{postId}")
    public ResponseEntity<Page<ComentarioResponse>> listarComentarioPost(
            @PathVariable Long postId,
            @PageableDefault(page = 0, size = 10, sort = "dataComentario") Pageable pageable){
        Page<ComentarioResponse> comentarios = comentarioService.listarComentariosPost(postId, pageable);
        return ResponseEntity.ok(comentarios);
    }

    @GetMapping("/{comentarioId}")
    public ResponseEntity<ComentarioResponse> listarComentarioUnico(
            @PathVariable Long comentarioId){
        return ResponseEntity.ok(comentarioService.listarUnicoComentario(comentarioId));
    }

}
