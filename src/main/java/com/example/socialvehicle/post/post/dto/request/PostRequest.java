package com.example.socialvehicle.post.post.dto.request;

import jakarta.validation.constraints.AssertTrue;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostRequest {

    // Opcional, ou um ou outro
    private String midiaURL;
    private String descricao;

    @AssertTrue(message = "O post não pode ser vazio. Envie uma mídia ou uma descrição.")
    public boolean isPostValido() {
        boolean temMidia = midiaURL != null && !midiaURL.trim().isEmpty();
        boolean temDescricao = descricao != null && !descricao.trim().isEmpty();
        return temMidia || temDescricao;
    }

}
