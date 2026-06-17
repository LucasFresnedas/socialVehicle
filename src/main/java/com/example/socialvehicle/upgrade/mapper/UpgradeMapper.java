package com.example.socialvehicle.upgrade.mapper;

import com.example.socialvehicle.upgrade.dto.request.UpgradeRequest;
import com.example.socialvehicle.upgrade.dto.response.UpgradeResponse;
import com.example.socialvehicle.upgrade.model.Upgrade;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UpgradeMapper {

    Upgrade toEntity(UpgradeRequest upgradeRequest);

    // (Upgrade -> Veiculo -> Usuario)
    @Mapping(source = "veiculo.id", target = "veiculoId")

    // Veículo
    @Mapping(source = "veiculo.montadora", target = "montadora")
    @Mapping(source = "veiculo.modelo", target = "modelo")

    // Usuário
    @Mapping(source = "veiculo.usuario.username", target = "username")
    @Mapping(source = "veiculo.usuario.nome", target = "nome")
    @Mapping(source = "veiculo.usuario.sobrenome", target = "sobrenome")
    @Mapping(source = "veiculo.usuario.fotoURL", target = "fotoUserURL")
    UpgradeResponse toResponse(Upgrade upgrade);

}
