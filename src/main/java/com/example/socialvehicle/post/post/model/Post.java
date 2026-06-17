package com.example.socialvehicle.post.post.model;

import com.example.socialvehicle.usuario.model.Usuario;
import jakarta.persistence.*;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Formula;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    // Opcionais, ou um outro
    private String midiaURL;
    private String descricao;

    @NotNull
    @Column(name = "data_publicacao")
    private LocalDateTime dataPublicacao;

    // -- SUBQUERIES --
    @Formula("(SELECT count(*) FROM curtidas c WHERE c.post_id = id)")
    private Long totalCurtidas;

    @Formula("(SELECT count(*) FROM comentarios c WHERE c.post_id = id)")
    private Long totalComentarios;

    // Validação a nível de classe
    @AssertTrue(message = "O post deve conter pelo menos uma mídia (foto/vídeo) ou uma descrição textualmente válida.")
    @Transient
    public boolean isPostValido() {
        boolean temMidia = midiaURL != null && !midiaURL.trim().isEmpty();
        boolean temDescricao = descricao != null && !descricao.trim().isEmpty();
        return temMidia || temDescricao;
    }

}
