package com.example.socialvehicle.documento.service.escrita;

import com.example.socialvehicle.documento.dto.request.DocumentoRequest;
import com.example.socialvehicle.documento.dto.request.DocumentoRequestAlterar;
import com.example.socialvehicle.documento.mapper.DocumentoMapper;
import com.example.socialvehicle.documento.model.Documento;
import com.example.socialvehicle.documento.repository.DocumentoRepository;
import com.example.socialvehicle.veiculo.model.Veiculo;
import com.example.socialvehicle.veiculo.service.leitura.VeiculoServiceLeitura;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class DocumentoServiceEscrita {

    // Injeção de dependências
    private final DocumentoRepository documentoRepository;
    private final DocumentoMapper mapper;
    private final VeiculoServiceLeitura veiculoServiceLeitura;

    public void saveDocumento(Long veiculoId,
                              DocumentoRequest documentoRequest, String email){

        // Busca o veículo
        Veiculo veiculo = veiculoServiceLeitura.findByIdEntity(veiculoId);

        // Validação
        if (!veiculo.getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação Inválida.");
        }

        // Monta o objeto
        Documento documento = mapper.toEntity(documentoRequest);
        documento.setVeiculo(veiculo);
        documento.setDataRegistro(LocalDateTime.now());
        documento.setUltimaModificacao(LocalDateTime.now());

        // Cadastra
        documentoRepository.save(documento);
    }

    public void pagarDocumento(Long documentoId,
                               DocumentoRequestAlterar documentoRequestAlterar, String email){
        // Busca o documentp
        Documento documento = documentoRepository.findById(documentoId)
                .orElseThrow(() -> new RuntimeException("Ação inválida."));

        // Validação
        if (!documento.getVeiculo().getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Grava alteração
        documento.setStatus(documentoRequestAlterar.getStatus());
        documento.setUltimaModificacao(LocalDateTime.now());
        documentoRepository.save(documento);
    }

}
