package com.example.socialvehicle.manutencao.mapper;

import com.example.socialvehicle.manutencao.dto.request.ManutencaoRequest;
import com.example.socialvehicle.manutencao.dto.response.ManutencaoResponse;
import com.example.socialvehicle.manutencao.model.Manutencao;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ManutencaoMapper {

    Manutencao toEntity(ManutencaoRequest manutencaoRequest);

    // (Manutenção -> Veiculo -> Usuario)
    @Mapping(source = "veiculo.id", target = "veiculoId")

    // Veículo
    @Mapping(source = "veiculo.montadora", target = "montadora")
    @Mapping(source = "veiculo.modelo", target = "modelo")

    // Usuário
    @Mapping(source = "veiculo.usuario.username", target = "username")
    @Mapping(source = "veiculo.usuario.nome", target = "nome")
    @Mapping(source = "veiculo.usuario.sobrenome", target = "sobrenome")
    @Mapping(source = "veiculo.usuario.fotoURL", target = "fotoUserURL")
    ManutencaoResponse toResponse(Manutencao manutencao);

}
