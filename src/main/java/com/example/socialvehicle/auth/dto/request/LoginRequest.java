package com.example.socialvehicle.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    // Atributos
    @NotBlank
    @Email
    private String email;
    @NotBlank
    private String senha;

}
