package com.example.socialvehicle.upgrade.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpgradeRequest {

    // Opcional
    private String fotoURL;

    @NotBlank
    private String titulo;

    // Opcional
    private String descricao;

    @NotNull
    private Double valorPago;

    // Opcional
    private Double quilometragem;

    // Opcional
    private String estabelecimento;

    // Opcional
    private String observacao;

}
