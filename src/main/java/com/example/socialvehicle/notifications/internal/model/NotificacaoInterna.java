package com.example.socialvehicle.notifications.internal.model;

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
@Table(name = "notificacoes_internas")
public class NotificacaoInterna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "remetente_id")
    private Usuario remetente;

    @ManyToOne
    @JoinColumn(name = "destinatario_id", nullable = false)
    private Usuario destinatario;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

    public enum Tipo{
        COMENTARIO,
        CURTIDA
    }

    @NotNull
    @Enumerated(EnumType.STRING)
    private Tipo tipoNotificacao;

    @NotBlank
    private String descricao;

    @NotNull
    private Boolean lida = false;

    @NotNull
    @Column(name = "data_notificacao")
    private LocalDateTime dataNotificacao;

}
