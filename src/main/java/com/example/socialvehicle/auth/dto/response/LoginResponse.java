package com.example.socialvehicle.auth.dto.response;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class LoginResponse {

    // Atributos
    private String token;
    private String tipo = "Bearer";

    // Construtor
    public LoginResponse(String token){
        this.token = token;
    }
}
