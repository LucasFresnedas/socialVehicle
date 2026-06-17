package com.example.socialvehicle.usuario.mapper;

import com.example.socialvehicle.usuario.dto.request.UsuarioRequest;
import com.example.socialvehicle.usuario.dto.response.UsuarioResponse;
import com.example.socialvehicle.usuario.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    Usuario toEntity(UsuarioRequest usuarioRequest);
    UsuarioResponse toResponse(Usuario usuario);
}
