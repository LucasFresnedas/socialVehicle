package com.example.socialvehicle.ipva.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IPVARequestAlterar {

    @NotNull
    @PositiveOrZero(message = "O valor adicional não pode ser negativo.")
    private Double valorAdicional;

}
