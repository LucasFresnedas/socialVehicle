package com.example.socialvehicle.post.curtida.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CurtidaResponse {
    private Long id; // ID da curtida
    private String username;
    private String nome;
    private String sobrenome;
    private String fotoUserURL;
}
