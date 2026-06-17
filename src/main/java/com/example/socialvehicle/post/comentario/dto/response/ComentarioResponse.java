package com.example.socialvehicle.post.comentario.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ComentarioResponse {

    // Dados do comentário
    private Long id;
    private Long comentadorId;
    private Long postId;
    private String texto;
    private LocalDateTime dataComentario;

    // Dados do usuário
    private String username;
    private String nome;
    private String sobrenome;
    private String fotoUserURL;
}
