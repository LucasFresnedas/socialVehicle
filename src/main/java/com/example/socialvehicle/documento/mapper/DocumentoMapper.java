package com.example.socialvehicle.documento.mapper;

import com.example.socialvehicle.documento.dto.request.DocumentoRequest;
import com.example.socialvehicle.documento.dto.response.DocumentoResponse;
import com.example.socialvehicle.documento.model.Documento;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DocumentoMapper {

    Documento toEntity(DocumentoRequest documentoRequest);

    // (Documento -> Veiculo -> Usuario)
    @Mapping(source = "veiculo.id", target = "veiculoId")

    // Veículo
    @Mapping(source = "veiculo.montadora", target = "montadora")
    @Mapping(source = "veiculo.modelo", target = "modelo")

    // Usuário
    @Mapping(source = "veiculo.usuario.username", target = "username")
    @Mapping(source = "veiculo.usuario.nome", target = "nome")
    @Mapping(source = "veiculo.usuario.sobrenome", target = "sobrenome")
    @Mapping(source = "veiculo.usuario.fotoURL", target = "fotoURL")
    DocumentoResponse toResponse(Documento documento);

}
