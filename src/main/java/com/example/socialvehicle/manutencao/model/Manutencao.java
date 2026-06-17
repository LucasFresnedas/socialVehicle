package com.example.socialvehicle.manutencao.model;

import com.example.socialvehicle.veiculo.model.Veiculo;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
public class Manutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "veiculo_id", nullable = false)
    private Veiculo veiculo;

    // Opcional
    private String fotoURL;

    public enum Tipo{
        TROCA_OLEO,
        MECANICA,
        FUNILARIA,
        ELETRICA,
        HIGIENIZACAO,
        OUTROS
    }

    @NotNull
    @Enumerated(EnumType.STRING)
    private Tipo tipoManutencao;

    // Opcional
    private String descricao;

    @NotNull
    @Column(name = "valor_pago")
    private Double valorPago;

    // Opcional
    private Double quilometragem;

    // Opcional
    private String estabelecimento;

    // Opcional
    private String observacao;

    @NotNull
    @Column(name = "data_registro")
    private LocalDateTime dataRegistro;

}
