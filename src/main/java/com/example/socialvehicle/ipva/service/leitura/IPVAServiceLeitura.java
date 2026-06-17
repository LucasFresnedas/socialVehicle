package com.example.socialvehicle.ipva.service.leitura;

import com.example.socialvehicle.ipva.dto.response.IPVAResponse;
import com.example.socialvehicle.ipva.mapper.IPVAMapper;
import com.example.socialvehicle.ipva.model.IPVA;
import com.example.socialvehicle.ipva.repository.IPVARepository;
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
public class IPVAServiceLeitura {

    // Injeção de dependência
    private final IPVARepository ipvaRepository;
    private final IPVAMapper mapper;
    private final UsuarioServiceLeitura usuarioServiceLeitura;
    private final VeiculoServiceLeitura veiculoServiceLeitura;

    // Lista todos os IPVAs de um único usuário
    public Page<IPVAResponse> listarIPVA(String email, Pageable pageable){

        // Procura o usuário
        Usuario usuario = usuarioServiceLeitura.findEntityByEmail(email);
        // Seta o ID
        Long id = usuario.getId();
        // Retorna os IPVAs por usuário
        return ipvaRepository.findByVeiculoUsuarioId(id, pageable).map(mapper::toResponse);

    }

    // Lista IPVA por veiculo
    public Page<IPVAResponse> listarIPVAVeiculo(Long idVeiculo, String email, Pageable pageable){

        // Buca o veículo
        Veiculo veiculo = veiculoServiceLeitura.findByIdEntity(idVeiculo);

        // Validação
        if (!veiculo.getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida.");
        }

        // Retorno
        return ipvaRepository.findByVeiculoId(idVeiculo, pageable).map(mapper::toResponse);
    }

    // Lista um único IPVA com validação de email Logado
    public IPVAResponse listarIPVAUnico(Long id, String email){

        IPVA ipva = ipvaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ação inválida"));

        if (!ipva.getVeiculo().getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida");
        }

        return mapper.toResponse(ipva);

    }
}
