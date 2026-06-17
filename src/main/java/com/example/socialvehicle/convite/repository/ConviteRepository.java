package com.example.socialvehicle.convite.repository;

import com.example.socialvehicle.convite.model.Convite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ConviteRepository extends JpaRepository<Convite, Long> {

    Optional<Convite> findByToken(String token);
    Optional<Convite> findByIdAndUsuarioEmail(Long id, String email);

    @Query("SELECT c FROM Convite c JOIN FETCH c.usuario WHERE c.usuario.email = :email")
    List<Convite> findByUsuarioEmail(String email);
}
