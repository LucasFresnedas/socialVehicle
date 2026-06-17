package com.example.socialvehicle.post.curtida.repository;

import com.example.socialvehicle.post.curtida.model.Curtida;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CurtidaRepository extends JpaRepository<Curtida, Long> {

    @Query(value = "SELECT c FROM Curtida c JOIN FETCH c.post p JOIN FETCH c.curtidor u WHERE c.post.id = :postId",
            countQuery = "SELECT count(c) FROM Curtida c JOIN c.post p JOIN c.curtidor u WHERE c.post.id = :postId")
    Page<Curtida> findByPostId(@Param("postId") Long postId, Pageable pageable);

    // Validação
    Optional<Curtida> findByCurtidorEmailAndPostId(String email, Long postId);
}
