package com.example.socialvehicle.veiculo.service.escrita;

import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.service.leitura.UsuarioServiceLeitura;
import com.example.socialvehicle.veiculo.dto.request.VeiculoRequest;
import com.example.socialvehicle.veiculo.mapper.VeiculoMapper;
import com.example.socialvehicle.veiculo.model.Veiculo;
import com.example.socialvehicle.veiculo.repository.VeiculoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
@AllArgsConstructor
@Transactional
public class VeiculoServiceEscrita {

    // Atributos
    private final VeiculoRepository veiculoRepository;
    private final VeiculoMapper mapper;
    private final UsuarioServiceLeitura usuarioServiceLeitura;

    // Métodos
    public void saveVeiculo(VeiculoRequest veiculoRequest, String emailUsuario){

        // Validação
        if (veiculoRequest.getPlaca() != null && !veiculoRequest.getPlaca().isBlank()) {
            if (veiculoRepository.existsByPlaca(veiculoRequest.getPlaca())) {
                throw new RuntimeException("Placa já registrada.");
            }
        }

        // Busca o usuário
        Usuario usuario = usuarioServiceLeitura.findEntityByEmail(emailUsuario);

        // Inicia a construção do veículo
        Veiculo veiculo = mapper.toEntity(veiculoRequest);
        veiculo.setUsuario(usuario);
        veiculo.setDataRegistro(LocalDateTime.now());
        // Cadastro
        veiculoRepository.save(veiculo);
    }

    public void updateVeiculo(Long id, VeiculoRequest veiculoRequest, String emailUsuario){

        // Busca o veiculo a ser atualizado
        Veiculo veiculo = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veiculo Inválido"));

        if (!veiculo.getUsuario().getEmail().equals(emailUsuario)){
            throw new RuntimeException("Ação inválida");
        }

        // Validação
        if (veiculoRequest.getPlaca() != null && !veiculoRequest.getPlaca().isBlank()) {
            if (!Objects.equals(veiculo.getPlaca(), veiculoRequest.getPlaca())) {
                if (veiculoRepository.existsByPlaca(veiculoRequest.getPlaca())) {
                    throw new RuntimeException("Placa já registrada.");
                }
            }
        }

        veiculo.setFotoURL(veiculoRequest.getFotoURL());
        veiculo.setMontadora(veiculoRequest.getMontadora());
        veiculo.setModelo(veiculoRequest.getModelo());
        veiculo.setAnoFabricacao(veiculoRequest.getAnoFabricacao());
        veiculo.setMotor(veiculoRequest.getMotor());
        veiculo.setPlaca(veiculoRequest.getPlaca());
        veiculo.setFipe(veiculoRequest.getFipe());
        veiculo.setCombustivel(veiculoRequest.getCombustivel());
        veiculoRepository.save(veiculo);

    }

    public void deleteVeiculo(Long id, String email){

        // Busca o veiculo
        Veiculo veiculo = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID inválido"));

        // Validação
        if (!veiculo.getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        // Exclusão
        veiculoRepository.deleteById(id);

    }
}
