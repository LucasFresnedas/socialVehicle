package com.example.socialvehicle.manutencao.service.leitura;

import com.example.socialvehicle.manutencao.dto.response.ManutencaoResponse;
import com.example.socialvehicle.manutencao.mapper.ManutencaoMapper;
import com.example.socialvehicle.manutencao.repository.ManutencaoRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class ManutencaoServiceLeitura {

    // Injeção de dependências
    private final ManutencaoRepository manutencaoRepository;
    private final ManutencaoMapper mapper;

    // Métodos
    public Page<ManutencaoResponse> listarManutencaoVeiculo(Long veiculoId, Pageable pageable){
        return manutencaoRepository.findByVeiculoId(veiculoId, pageable).map(mapper::toResponse);
    }

    public ManutencaoResponse listarManutencaoUnica(Long manutencaoId){
        return mapper.toResponse(manutencaoRepository.findById(manutencaoId)
                .orElseThrow(() -> new RuntimeException("Manutenção não encontrada")));
    }

}
