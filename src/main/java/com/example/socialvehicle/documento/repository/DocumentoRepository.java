package com.example.socialvehicle.documento.repository;

import com.example.socialvehicle.documento.model.Documento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentoRepository extends JpaRepository<Documento, Long> {

    @Query(value = "SELECT d FROM Documento d JOIN FETCH d.veiculo v JOIN FETCH v.usuario WHERE v.usuario.id = :usuarioId",
            countQuery = "SELECT count(d) FROM Documento d JOIN d.veiculo v WHERE v.usuario.id = :usuarioId")
    Page<Documento> findByDocumentoUsuarioId(@Param("usuarioId") Long usuarioId, Pageable pageable);

    @Query(value = "SELECT d FROM Documento d JOIN FETCH d.veiculo v JOIN FETCH v.usuario WHERE v.id = :veiculoId",
            countQuery = "SELECT count(d) FROM Documento d JOIN d.veiculo v WHERE v.id = :veiculoId")
    Page<Documento> findByVeiculoId(@Param("veiculoId") Long veiculoId, Pageable pageable);
}
