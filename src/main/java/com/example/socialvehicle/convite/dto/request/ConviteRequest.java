package com.example.socialvehicle.convite.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConviteRequest {

    @NotBlank(message = "O e-mail do convidado é obrigatório")
    @Email(message = "Insira um e-mail válido")
    private String emailConvidado;
}
