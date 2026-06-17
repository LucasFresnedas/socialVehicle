package com.example.socialvehicle.post.post.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class PostResponse {

    // Informações do post
    private Long id;
    private Long usuarioId;
    private String midiaURL;
    private String descricao;
    private LocalDateTime dataPublicacao;

    // Dados do usuário
    private String username;
    private String nome;
    private String sobrenome;
    private String fotoUserURL;

    // Subqueries
    private Long totalCurtidas;
    private Long totalComentarios;

}
