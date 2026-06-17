package com.example.socialvehicle.documento.service.leitura;

import com.example.socialvehicle.documento.dto.response.DocumentoResponse;
import com.example.socialvehicle.documento.mapper.DocumentoMapper;
import com.example.socialvehicle.documento.model.Documento;
import com.example.socialvehicle.documento.repository.DocumentoRepository;
import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.service.leitura.UsuarioServiceLeitura;
import com.example.socialvehicle.veiculo.model.Veiculo;
import com.example.socialvehicle.veiculo.service.leitura.VeiculoServiceLeitura;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class DocumentoServiceLeitura {

    // Injeção de dependência
    private DocumentoRepository documentoRepository;
    private DocumentoMapper mapper;
    private UsuarioServiceLeitura usuarioServiceLeitura;
    private VeiculoServiceLeitura veiculoServiceLeitura;

    // Métodos

    public Page<DocumentoResponse> listarDocumentos(String email, Pageable pageable){
        // Busca o usuário
        Usuario usuario = usuarioServiceLeitura.findEntityByEmail(email);
        Long id = usuario.getId();
        // Devolve lista dos documentos
        return documentoRepository.findByDocumentoUsuarioId(id, pageable).map(mapper::toResponse);
    }

    public Page<DocumentoResponse> listarDocumentosVeiculo(Long veiculoId,
                                                           String email, Pageable pageable){
        // Busca o veículo
        Veiculo veiculo = veiculoServiceLeitura.findByIdEntity(veiculoId);

        // Validação
        if (!veiculo.getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida.");
        }

        // Retorna os documentos relacionados ao veículo
        return documentoRepository.findByVeiculoId(veiculoId, pageable).map(mapper::toResponse);
    }

    public DocumentoResponse listarDocumentoUnico(Long documentoId, String email){

        // Busca o documento
        Documento documento = documentoRepository.findById(documentoId)
                .orElseThrow(() -> new RuntimeException("Ação inválida."));

        // Validação
        if (!documento.getVeiculo().getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Retorna o documento
        return mapper.toResponse(documento);
    }

}
