package com.example.socialvehicle.manutencao.dto.response;

import com.example.socialvehicle.manutencao.model.Manutencao;
import com.example.socialvehicle.veiculo.model.Veiculo;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ManutencaoResponse {

    // Dados da manutenção
    private Long id;
    private Long veiculoId;
    private String fotoURL;
    private Manutencao.Tipo tipoManutencao;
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
