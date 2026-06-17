package com.example.socialvehicle.upgrade.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UpgradeResponse {
    // Dados do Upgrade
    private Long id;
    private Long veiculoId;
    private String fotoURL;
    private String titulo;
    private String descricao;
    private Double valorPago;
    private Double quilometragem;
    private String estabelecimento;
    private String observacao;
    private LocalDateTime dataRegistro;

    // Dados do Veiculo
    private String montadora;
    private String modelo;

    // Dados do usuário
    private String username;
    private String nome;
    private String sobrenome;
    private String fotoUserURL;
}
