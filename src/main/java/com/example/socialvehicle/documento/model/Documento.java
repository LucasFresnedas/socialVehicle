package com.example.socialvehicle.documento.model;

import com.example.socialvehicle.veiculo.model.Veiculo;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Documento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "veiculo_id", nullable = false)
    private Veiculo veiculo;

    @NotNull
    @Column(name = "ano_referencia")
    private Integer anoReferencia;

    @NotNull
    private Double valorTotal;

    public enum TipoStatus{
        ABERTO,
        PAGO
    }

    @NotNull
    @Enumerated(EnumType.STRING)
    private TipoStatus status;

    @Column(name = "data_registro", updatable = false)
    private LocalDateTime dataRegistro;

    @Column(name = "ultima_modificacao")
    private LocalDateTime ultimaModificacao;

}
