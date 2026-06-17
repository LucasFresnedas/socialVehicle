package com.example.socialvehicle.documento.dto.request;

import com.example.socialvehicle.documento.model.Documento;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentoRequest {

    @NotNull
    private Integer anoReferencia;

    @NotNull
    private Double valorTotal;

    @NotNull
    private Documento.TipoStatus status;
}
