package com.example.socialvehicle.post.post.mapper;

import com.example.socialvehicle.post.post.dto.request.PostRequest;
import com.example.socialvehicle.post.post.dto.response.PostResponse;
import com.example.socialvehicle.post.post.model.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PostMapper {

    Post toEntity(PostRequest postRequest);

    // (Post -> Usuario)
    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "usuario.username", target = "username")
    @Mapping(source = "usuario.nome", target = "nome")
    @Mapping(source = "usuario.sobrenome", target = "sobrenome")
    @Mapping(source = "usuario.fotoURL", target = "fotoUserURL")
    PostResponse toResponse(Post post);

}
