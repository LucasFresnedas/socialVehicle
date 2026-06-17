package com.example.socialvehicle.manutencao.dto.request;

import com.example.socialvehicle.manutencao.model.Manutencao;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ManutencaoRequest {

    // Opcional
    private String fotoURL;

    @NotNull
    private Manutencao.Tipo tipoManutencao;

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
