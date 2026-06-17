package com.example.socialvehicle.veiculo.dto.response;
import com.example.socialvehicle.veiculo.model.Veiculo;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class VeiculoResponse {

    // Dados do veículo
    private Long id;
    private Long usuarioId;
    private String fotoURL;
    private String montadora;
    private String modelo;
    private Integer anoFabricacao;
    private Double motor;
    private String placa;
    private Double fipe;
    private Veiculo.tipo_combustivel combustivel;
    private LocalDateTime dataRegistro;

    // Dados do dono do carro
    private String username;
    private String nome;
    private String sobrenome;

}
