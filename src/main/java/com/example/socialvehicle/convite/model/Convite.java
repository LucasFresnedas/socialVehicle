package com.example.socialvehicle.convite.model;

import com.example.socialvehicle.usuario.model.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "convite",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"token"})
        }
)
public class Convite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(nullable = false)
    private String token;

    @Column(nullable = false)
    private String emailConvidado;

    @Column(nullable = false)
    private Boolean utilizado = false;

    @Column(nullable = false)
    private LocalDateTime expiracao;

}
