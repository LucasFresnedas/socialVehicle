package com.example.socialvehicle.upgrade.repository;

import com.example.socialvehicle.documento.model.Documento;
import com.example.socialvehicle.upgrade.model.Upgrade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UpgradeRepository extends JpaRepository<Upgrade, Long> {

    @Query(value = "SELECT u FROM Upgrade u JOIN FETCH u.veiculo v JOIN FETCH v.usuario WHERE v.id = :veiculoId",
            countQuery = "SELECT count(u) FROM Upgrade u JOIN u.veiculo v WHERE v.id = :veiculoId")
    Page<Upgrade> findByVeiculoId(@Param("veiculoId") Long veiculoId, Pageable pageable);

}
