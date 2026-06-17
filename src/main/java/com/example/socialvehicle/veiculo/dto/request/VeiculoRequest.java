package com.example.socialvehicle.veiculo.dto.request;
import com.example.socialvehicle.veiculo.model.Veiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VeiculoRequest {

    private String fotoURL;

    @NotBlank
    private String montadora;

    @NotBlank
    private String modelo;

    @NotNull
    private Integer anoFabricacao;

    @NotNull
    private Double motor;

    // Opcional
    private String placa;

    @NotNull
    private Double fipe;

    @NotNull
    private Veiculo.tipo_combustivel combustivel;

}
