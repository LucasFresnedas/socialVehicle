package com.example.socialvehicle.veiculo.mapper;

import com.example.socialvehicle.veiculo.dto.request.VeiculoRequest;
import com.example.socialvehicle.veiculo.dto.response.VeiculoResponse;
import com.example.socialvehicle.veiculo.model.Veiculo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VeiculoMapper {

    Veiculo toEntity(VeiculoRequest veiculoRequest);

    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "usuario.username", target = "username")
    @Mapping(source = "usuario.nome", target = "nome")
    @Mapping(source = "usuario.sobrenome", target = "sobrenome")
    VeiculoResponse toResponse(Veiculo veiculo);

}
