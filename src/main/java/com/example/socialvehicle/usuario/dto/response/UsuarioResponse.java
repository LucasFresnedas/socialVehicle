package com.example.socialvehicle.usuario.dto.response;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioResponse {
    private Long id;
    private String fotoURL;
    private String nome;
    private String sobrenome;
    private String username;
    private String email;
}
