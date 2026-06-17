package com.example.socialvehicle.post.post.repository;

import com.example.socialvehicle.post.post.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    @Query(value = "SELECT p FROM Post p JOIN FETCH p.usuario",
            countQuery = "SELECT count(p) FROM Post p JOIN p.usuario")
    Page<Post> findAllCustom(Pageable pageable);

    @Query(value = "SELECT p FROM Post p JOIN FETCH p.usuario WHERE p.usuario.id = :usuarioId",
            countQuery = "SELECT count(p) FROM Post p JOIN p.usuario WHERE p.usuario.id = :usuarioId")
    Page<Post> findByUsuarioId(Long usuarioId, Pageable pageable);

}
