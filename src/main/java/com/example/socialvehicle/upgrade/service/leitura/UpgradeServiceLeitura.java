package com.example.socialvehicle.upgrade.service.leitura;

import com.example.socialvehicle.upgrade.dto.response.UpgradeResponse;
import com.example.socialvehicle.upgrade.mapper.UpgradeMapper;
import com.example.socialvehicle.upgrade.repository.UpgradeRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class UpgradeServiceLeitura {

    // Injeção de dependências
    private final UpgradeRepository upgradeRepository;
    private final UpgradeMapper mapper;

    public Page<UpgradeResponse> listarUpgradesVeiculo(Long veiculoId, Pageable pageable){
        return upgradeRepository.findByVeiculoId(veiculoId, pageable).map(mapper::toResponse);
    }

    public UpgradeResponse listarUpgradeUnico(Long upgradeId){
        return mapper.toResponse(upgradeRepository.findById(upgradeId)
                .orElseThrow(() -> new RuntimeException("Upgrade não encontrado")));
    }

}
