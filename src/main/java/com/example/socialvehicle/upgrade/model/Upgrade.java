package com.example.socialvehicle.upgrade.model;

import com.example.socialvehicle.veiculo.model.Veiculo;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Upgrade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "veiculo_id", nullable = false)
    private Veiculo veiculo;

    // Opcional
    private String fotoURL;

    @NotBlank
    private String titulo;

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
