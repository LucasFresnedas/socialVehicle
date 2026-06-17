package com.example.socialvehicle.ipva.repository;

import com.example.socialvehicle.ipva.model.IPVA;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IPVARepository extends JpaRepository<IPVA, Long> {

    @Query(value = "SELECT i FROM IPVA i JOIN FETCH i.veiculo v JOIN FETCH v.usuario WHERE v.usuario.id = :usuarioId",
            countQuery = "SELECT count(i) FROM IPVA i JOIN i.veiculo v WHERE v.usuario.id = :usuarioId")
    Page<IPVA> findByVeiculoUsuarioId(@Param("usuarioId") Long usuarioId, Pageable pageable);

    @Query(value = "SELECT i FROM IPVA i JOIN FETCH i.veiculo v JOIN FETCH v.usuario WHERE v.id = :veiculoId",
            countQuery = "SELECT count(i) FROM IPVA i JOIN i.veiculo v WHERE v.id = :veiculoId")
    Page<IPVA> findByVeiculoId(@Param("veiculoId") Long veiculoId, Pageable pageable);

}
