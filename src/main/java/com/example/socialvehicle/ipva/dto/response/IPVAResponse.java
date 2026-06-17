package com.example.socialvehicle.ipva.dto.response;

import com.example.socialvehicle.ipva.model.IPVA;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class IPVAResponse {

    // Dados do IPVA
    private Long id;
    private Long veiculoId;
    private Boolean isento;
    private Integer anoReferencia;
    private Double valorTotal;
    private Double valorPago;
    private IPVA.TipoStatus status;
    private LocalDateTime dataRegistro;
    private  LocalDateTime ultimaModificacao;

    // Dados do Veiculo
    private String montadora;
    private String modelo;

    // Dados do usuário
    private String username;
    private String nome;
    private String sobrenome;
    private String fotoURL;

}
