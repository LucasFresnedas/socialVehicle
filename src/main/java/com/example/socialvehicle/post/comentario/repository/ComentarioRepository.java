package com.example.socialvehicle.post.comentario.repository;

import com.example.socialvehicle.post.comentario.model.Comentario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, Long> {

    @Query(value = "SELECT c FROM Comentario c JOIN FETCH c.post p JOIN FETCH c.comentador u WHERE c.post.id = :postId",
            countQuery = "SELECT count(c) FROM Comentario c WHERE c.post.id = :postId")
    Page<Comentario> findByPostId(@Param("postId") Long postId, Pageable pageable);

}
