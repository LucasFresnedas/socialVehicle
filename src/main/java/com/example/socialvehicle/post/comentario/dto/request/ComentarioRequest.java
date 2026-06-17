package com.example.socialvehicle.post.comentario.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComentarioRequest {
    @NotBlank
    private String texto;
}
