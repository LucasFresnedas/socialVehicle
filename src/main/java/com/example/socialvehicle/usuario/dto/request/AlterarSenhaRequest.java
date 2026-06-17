package com.example.socialvehicle.usuario.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AlterarSenhaRequest {
    @NotBlank
    private String senhaAtual;
    @NotBlank
    private String novaSenha;
}
