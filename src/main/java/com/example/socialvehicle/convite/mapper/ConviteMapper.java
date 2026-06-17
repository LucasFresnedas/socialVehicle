package com.example.socialvehicle.convite.mapper;
import com.example.socialvehicle.convite.dto.response.ConviteResponse;
import com.example.socialvehicle.convite.model.Convite;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ConviteMapper {
    @Mapping(source = "usuario.nome", target = "nomeUsuarioConvidou")
    ConviteResponse toResponse(Convite convite);
}
