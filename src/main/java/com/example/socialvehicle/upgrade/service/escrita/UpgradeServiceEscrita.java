package com.example.socialvehicle.upgrade.service.escrita;


import com.example.socialvehicle.upgrade.dto.request.UpgradeRequest;
import com.example.socialvehicle.upgrade.mapper.UpgradeMapper;
import com.example.socialvehicle.upgrade.model.Upgrade;
import com.example.socialvehicle.upgrade.repository.UpgradeRepository;
import com.example.socialvehicle.veiculo.model.Veiculo;
import com.example.socialvehicle.veiculo.service.leitura.VeiculoServiceLeitura;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class UpgradeServiceEscrita {

    // Injeção de dependência
    private final UpgradeRepository upgradeRepository;
    private final UpgradeMapper mapper;
    private final VeiculoServiceLeitura veiculoServiceLeitura;

    // Métodos

    public void saveUpgrade(Long veiculoId, UpgradeRequest upgradeRequest, String email){

        // Procura o veículo
        Veiculo veiculo = veiculoServiceLeitura.findByIdEntity(veiculoId);

        // Validação
        if (!veiculo.getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Monta o objeto
        Upgrade upgrade = mapper.toEntity(upgradeRequest);
        upgrade.setVeiculo(veiculo);
        upgrade.setDataRegistro(LocalDateTime.now());

        // Cadastra
        upgradeRepository.save(upgrade);

    }

    public void updateUpgrade(Long upgradeId, UpgradeRequest upgradeRequest, String email){

        // Busca o upgrade
        Upgrade upgrade = upgradeRepository.findById(upgradeId)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));

        // Validação
        if (!upgrade.getVeiculo().getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Atualiza os dados
        upgrade.setFotoURL(upgradeRequest.getFotoURL());
        upgrade.setTitulo(upgradeRequest.getTitulo());
        upgrade.setDescricao(upgradeRequest.getDescricao());
        upgrade.setValorPago(upgradeRequest.getValorPago());
        upgrade.setQuilometragem(upgradeRequest.getQuilometragem());
        upgrade.setEstabelecimento(upgradeRequest.getEstabelecimento());
        upgrade.setObservacao(upgradeRequest.getObservacao());

        // Salva
        upgradeRepository.save(upgrade);

    }

    public void deleteUpgrade(Long upgradeId, String email){

        // Busca o upgrade
        Upgrade upgrade = upgradeRepository.findById(upgradeId)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));

        // Validação
        if (!upgrade.getVeiculo().getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Executa ação
        upgradeRepository.delete(upgrade);
    }

}
