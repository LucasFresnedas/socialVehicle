package com.example.socialvehicle.manutencao.repository;

import com.example.socialvehicle.manutencao.model.Manutencao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ManutencaoRepository extends JpaRepository<Manutencao, Long> {

    @Query(value = "SELECT m FROM Manutencao m JOIN FETCH m.veiculo v JOIN FETCH v.usuario WHERE v.id = :veiculoId",
            countQuery = "SELECT count(m) FROM Manutencao m JOIN m.veiculo v WHERE v.id = :veiculoId")
    Page<Manutencao> findByVeiculoId(@Param("veiculoId") Long veiculoId, Pageable pageable);

}
