package com.example.socialvehicle.ipva.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IPVARequest {

    @NotNull
    private Integer anoReferencia;

    @NotNull
    @PositiveOrZero(message = "O valor total não pode ser negativo.")
    private Double valorTotal;

    @NotNull
    @PositiveOrZero(message = "O valor pago não pode ser negativo.")
    private Double valorPago;

    private Boolean isento;

}
