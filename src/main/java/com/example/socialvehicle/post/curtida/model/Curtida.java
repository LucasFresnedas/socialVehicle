package com.example.socialvehicle.post.curtida.model;

import com.example.socialvehicle.post.post.model.Post;
import com.example.socialvehicle.usuario.model.Usuario;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@Table(
        name = "curtidas",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_usuario_post_curtida",
                columnNames = {"usuario_curtidor_id", "post_id"}
        )
)
public class Curtida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_curtidor_id", nullable = false)
    private Usuario curtidor;

    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;

    @NotNull
    @Column(name = "data_curtida")
    private LocalDateTime dataCurtida;
}
