package com.example.socialvehicle.veiculo.model;

import com.example.socialvehicle.usuario.model.Usuario;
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
@Table (
                name = "veiculo",
                uniqueConstraints = {
                        @UniqueConstraint(columnNames = {"placa"})
                }
        )
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    private String fotoURL;

    @NotBlank
    private String montadora;

    @NotBlank
    private String modelo;

    @NotNull
    @Column(name = "ano_fabricacao")
    private Integer anoFabricacao;

    @NotNull
    private Double motor;

    // Opcional
    private String placa;

    @NotNull
    private Double fipe;

    public enum tipo_combustivel{
        GASOLINA,
        ALCOOL,
        FLEX,
        DIESEL,
        ELETRICO,
        HIBRIDO
    }

    @NotNull
    @Enumerated(EnumType.STRING)
    private tipo_combustivel combustivel;

    @NotNull
    @Column(name = "data_registro")
    private LocalDateTime dataRegistro;

}
