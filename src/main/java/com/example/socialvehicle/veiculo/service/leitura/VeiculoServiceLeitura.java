package com.example.socialvehicle.veiculo.service.leitura;

import com.example.socialvehicle.veiculo.dto.response.VeiculoResponse;
import com.example.socialvehicle.veiculo.mapper.VeiculoMapper;
import com.example.socialvehicle.veiculo.model.Veiculo;
import com.example.socialvehicle.veiculo.repository.VeiculoRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class VeiculoServiceLeitura {

    // Injeção de dependência
    private final VeiculoRepository veiculoRepository;
    private final VeiculoMapper mapper;

    // Métodos
    public Page<VeiculoResponse> findAll(Pageable pageable){
        return veiculoRepository.findAllCustom(pageable)
                .map(mapper::toResponse);
    }

    public VeiculoResponse findById(Long id){
        return mapper.toResponse(veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID inválido")));
    }

    // Utilizado somente interno
    public Veiculo findByIdEntity(Long id){
        return veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID inválido"));
    }

    public Page<VeiculoResponse> findByUsuarioId(Long id, Pageable pageable){
        return veiculoRepository.findByUsuarioId(id, pageable).map(mapper::toResponse);
    }

    public Page<VeiculoResponse> findByMontadora(String montadora, Pageable pageable){
        return veiculoRepository
                .findByMontadoraContainingIgnoreCase(montadora, pageable)
                .map(mapper::toResponse);
    }

    public Page<VeiculoResponse> findByModelo(String modelo, Pageable pageable){
        return  veiculoRepository
                .findByModeloContainingIgnoreCase(modelo, pageable)
                .map(mapper::toResponse);
    }

    public Page<VeiculoResponse> buscarVeiculos(
            String montadora, String modelo, Pageable pageable) {
        if (montadora != null && modelo != null) {
            return veiculoRepository
                    .findByMontadoraContainingIgnoreCaseAndModeloContainingIgnoreCase
                            (montadora, modelo, pageable)
                    .map(mapper::toResponse);
        }
        if (montadora != null) {
            return findByMontadora(montadora, pageable);
        }
        if (modelo != null) {
            return findByModelo(modelo, pageable);
        }
        return findAll(pageable);
    }
}
