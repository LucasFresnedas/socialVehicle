package com.example.socialvehicle.convite.dto.response;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ConviteResponse {

    private Long id;
    private String token;
    private String emailConvidado;
    private Boolean utilizado;
    private LocalDateTime expiracao;
    private String nomeUsuarioConvidou;

}
