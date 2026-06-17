package com.example.socialvehicle.documento.dto.response;

import com.example.socialvehicle.documento.model.Documento;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class DocumentoResponse {

    // Dados do documento
    private Long id;
    private Long veiculoId;
    private Integer anoReferencia;
    private Double valorTotal;
    private Documento.TipoStatus status;
    private LocalDateTime dataRegistro;
    private LocalDateTime dataModificacao;

    // Dados do veiculo
    private String montadora;
    private String modelo;

    // Dados do usuário
    private String username;
    private String nome;
    private String sobrenome;
    private String fotoURL;
}
