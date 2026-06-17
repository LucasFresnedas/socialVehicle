package com.example.socialvehicle.notifications.internal.repository;

import com.example.socialvehicle.notifications.internal.model.NotificacaoInterna;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificacaoInternaRepository extends JpaRepository<NotificacaoInterna, Long> {

    @Query(value = "SELECT n FROM NotificacaoInterna n " +
            "LEFT JOIN FETCH n.post p " +
            "JOIN FETCH n.destinatario u " +
            "LEFT JOIN FETCH n.remetente r " +
            "WHERE n.destinatario.id = :destinatarioId",
            countQuery = "SELECT count(n) FROM NotificacaoInterna n WHERE n.destinatario.id = :destinatarioId")
    Page<NotificacaoInterna> findByDestinatarioId(@Param("destinatarioId") Long destinatarioId, Pageable pageable);

    @Modifying
    @Query("UPDATE NotificacaoInterna n SET n.lida = true WHERE n.destinatario.email = :email AND n.lida = false")
    void marcarTodasComoLidas(@Param("email") String email);
}
