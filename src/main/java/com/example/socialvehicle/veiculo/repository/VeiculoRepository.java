package com.example.socialvehicle.veiculo.repository;

import com.example.socialvehicle.veiculo.model.Veiculo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    @Query(value = "SELECT v FROM Veiculo v JOIN FETCH v.usuario WHERE v.usuario.id = :id",
            countQuery = "SELECT count(v) FROM Veiculo v WHERE v.usuario.id = :id")
    Page<Veiculo> findByUsuarioId(@Param("id") Long id, Pageable pageable);

    @Query(value = "SELECT v FROM Veiculo v JOIN FETCH v.usuario WHERE LOWER(v.montadora) LIKE LOWER(CONCAT('%', :montadora, '%'))",
            countQuery = "SELECT count(v) FROM Veiculo v WHERE LOWER(v.montadora) LIKE LOWER(CONCAT('%', :montadora, '%'))")
    Page<Veiculo> findByMontadoraContainingIgnoreCase(@Param("montadora") String montadora, Pageable pageable);

    @Query(value = "SELECT v FROM Veiculo v JOIN FETCH v.usuario WHERE LOWER(v.modelo) LIKE LOWER(CONCAT('%', :modelo, '%'))",
            countQuery = "SELECT count(v) FROM Veiculo v WHERE LOWER(v.modelo) LIKE LOWER(CONCAT('%', :modelo, '%'))")
    Page<Veiculo> findByModeloContainingIgnoreCase(@Param("modelo") String modelo, Pageable pageable);

    @Query(value = "SELECT v FROM Veiculo v JOIN FETCH v.usuario WHERE LOWER(v.montadora) LIKE LOWER(CONCAT('%', :montadora, '%')) AND LOWER(v.modelo) LIKE LOWER(CONCAT('%', :modelo, '%'))",
            countQuery = "SELECT count(v) FROM Veiculo v WHERE LOWER(v.montadora) LIKE LOWER(CONCAT('%', :montadora, '%')) AND LOWER(v.modelo) LIKE LOWER(CONCAT('%', :modelo, '%'))")
    Page<Veiculo> findByMontadoraContainingIgnoreCaseAndModeloContainingIgnoreCase(@Param("montadora") String montadora, @Param("modelo") String modelo, Pageable pageable);

    @Query(value = "SELECT v FROM Veiculo v JOIN FETCH v.usuario",
            countQuery = "SELECT count(v) FROM Veiculo v")
    Page<Veiculo> findAllCustom(Pageable pageable);

    // Validação
    boolean existsByPlaca(String placa);
}