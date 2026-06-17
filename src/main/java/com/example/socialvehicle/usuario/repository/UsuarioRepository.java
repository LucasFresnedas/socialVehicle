package com.example.socialvehicle.usuario.repository;

import com.example.socialvehicle.usuario.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Métodos
    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByUsername(String username);
    Page<Usuario> findByNomeContainingIgnoreCase(String nome, Pageable pageable);

    // Validações
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

}
