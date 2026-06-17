package com.example.socialvehicle.post.comentario.mapper;

import com.example.socialvehicle.post.comentario.dto.request.ComentarioRequest;
import com.example.socialvehicle.post.comentario.dto.response.ComentarioResponse;
import com.example.socialvehicle.post.comentario.model.Comentario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ComentarioMapper {

    Comentario toEntity(ComentarioRequest comentarioRequest);

    // Post
    @Mapping(source = "post.id", target = "postId")
    // (Comentario -> Usuario)
    @Mapping(source = "comentador.id", target = "comentadorId")
    @Mapping(source = "comentador.username", target = "username")
    @Mapping(source = "comentador.nome", target = "nome")
    @Mapping(source = "comentador.sobrenome", target = "sobrenome")
    @Mapping(source = "comentador.fotoURL", target = "fotoUserURL")
    ComentarioResponse toResponse(Comentario comentario);

}
