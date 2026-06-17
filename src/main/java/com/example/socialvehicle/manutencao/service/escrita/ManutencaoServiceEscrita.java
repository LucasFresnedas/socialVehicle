package com.example.socialvehicle.manutencao.service.escrita;

import com.example.socialvehicle.manutencao.dto.request.ManutencaoRequest;
import com.example.socialvehicle.manutencao.mapper.ManutencaoMapper;
import com.example.socialvehicle.manutencao.model.Manutencao;
import com.example.socialvehicle.manutencao.repository.ManutencaoRepository;
import com.example.socialvehicle.veiculo.model.Veiculo;
import com.example.socialvehicle.veiculo.service.leitura.VeiculoServiceLeitura;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class ManutencaoServiceEscrita {

    // Injeção de dependências
    private final ManutencaoRepository manutencaoRepository;
    private final ManutencaoMapper mapper;
    private final VeiculoServiceLeitura veiculoServiceLeitura;

    // Métodos

    public void saveManutencao(Long veiculoId,
                               ManutencaoRequest manutencaoRequest,
                               String email){
        // Busca o veículo
        Veiculo veiculo = veiculoServiceLeitura.findByIdEntity(veiculoId);

        // Validação
        if (!veiculo.getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Monta o objeto
        Manutencao manutencao = mapper.toEntity(manutencaoRequest);
        manutencao.setVeiculo(veiculo);
        manutencao.setDataRegistro(LocalDateTime.now());

        // Salva
        manutencaoRepository.save(manutencao);
    }

    public void updateManutencao(Long manutencaoId,
                                 ManutencaoRequest manutencaoRequest,
                                 String email){

        // Busca a manutenção
        Manutencao manutencao = manutencaoRepository.findById(manutencaoId)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));

        // Validação
        if (!manutencao.getVeiculo().getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Faz o update
        manutencao.setFotoURL(manutencaoRequest.getFotoURL());
        manutencao.setTipoManutencao(manutencaoRequest.getTipoManutencao());
        manutencao.setDescricao(manutencaoRequest.getDescricao());
        manutencao.setValorPago(manutencaoRequest.getValorPago());
        manutencao.setQuilometragem(manutencaoRequest.getQuilometragem());
        manutencao.setEstabelecimento(manutencaoRequest.getEstabelecimento());
        manutencao.setObservacao(manutencaoRequest.getObservacao());

        // Salva
        manutencaoRepository.save(manutencao);
    }

    public void deleteManutencao(Long manutencaoId, String email){

        // Busca a manutenção
        Manutencao manutencao = manutencaoRepository.findById(manutencaoId)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));

        // Validação
        if (!manutencao.getVeiculo().getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Executa a ação
        manutencaoRepository.delete(manutencao);
    }


}
