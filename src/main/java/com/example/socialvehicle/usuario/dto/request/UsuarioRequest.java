package com.example.socialvehicle.usuario.dto.request;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRequest {

    private String fotoURL;

    @NotBlank
    private String nome;

    @NotBlank
    private String sobrenome;

    @NotBlank
    private String username;

    @NotBlank
    private String email;

    @NotBlank
    private String senhaHash;

}
