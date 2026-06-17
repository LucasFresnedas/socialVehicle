package com.example.socialvehicle.ipva.mapper;

import com.example.socialvehicle.ipva.dto.request.IPVARequest;
import com.example.socialvehicle.ipva.dto.response.IPVAResponse;
import com.example.socialvehicle.ipva.model.IPVA;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IPVAMapper {

    IPVA toEntity(IPVARequest ipvaRequest);

    // (IPVA -> Veiculo -> Usuario)
    @Mapping(source = "veiculo.id", target = "veiculoId")

    // Veículo
    @Mapping(source = "veiculo.montadora", target = "montadora")
    @Mapping(source = "veiculo.modelo", target = "modelo")

    // Usuário
    @Mapping(source = "veiculo.usuario.username", target = "username")
    @Mapping(source = "veiculo.usuario.nome", target = "nome")
    @Mapping(source = "veiculo.usuario.sobrenome", target = "sobrenome")
    @Mapping(source = "veiculo.usuario.fotoURL", target = "fotoURL")
    IPVAResponse toResponse(IPVA ipva);

}
