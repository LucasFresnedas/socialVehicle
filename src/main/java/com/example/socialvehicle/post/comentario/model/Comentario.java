package com.example.socialvehicle.post.comentario.model;

import com.example.socialvehicle.post.post.model.Post;
import com.example.socialvehicle.usuario.model.Usuario;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
public class Comentario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_comentador_id", nullable = false)
    private Usuario comentador;

    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;

    @NotBlank
    private String texto;

    @NotNull
    @Column(name = "data_comentario")
    private LocalDateTime dataComentario;

}
