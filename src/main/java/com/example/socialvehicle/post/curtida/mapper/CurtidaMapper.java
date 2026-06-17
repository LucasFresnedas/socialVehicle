package com.example.socialvehicle.post.curtida.mapper;

import com.example.socialvehicle.post.curtida.dto.response.CurtidaResponse;
import com.example.socialvehicle.post.curtida.model.Curtida;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CurtidaMapper {

    // (Curtida -> Usuario)
    @Mapping(source = "curtidor.username", target = "username")
    @Mapping(source = "curtidor.nome", target = "nome")
    @Mapping(source = "curtidor.sobrenome", target = "sobrenome")
    @Mapping(source = "curtidor.fotoURL", target = "fotoUserURL")
    CurtidaResponse toResponse(Curtida curtida);
}
