package com.example.socialvehicle.convite.service.leitura;
import com.example.socialvehicle.convite.dto.response.ConviteResponse;
import com.example.socialvehicle.convite.mapper.ConviteMapper;
import com.example.socialvehicle.convite.model.Convite;
import com.example.socialvehicle.convite.repository.ConviteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class ConviteServiceLeitura {

    // Injeção de dependências
    private final ConviteRepository conviteRepository;
    private final ConviteMapper mapper;

    // Métodos
    public List<ConviteResponse> buscaConvite(String email){
        return conviteRepository.findByUsuarioEmail(email)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public ConviteResponse buscaConviteID(Long id, String email){
        return mapper.toResponse(conviteRepository.findByIdAndUsuarioEmail(id, email)
                .orElseThrow(() -> new RuntimeException("inválido")));
    }

    public ConviteResponse buscaConviteToken(String token){
        Convite convite = conviteRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Inválido"));

        // Validação de segurança
        if (convite.getUtilizado()) {
            throw new RuntimeException("Este convite já foi utilizado por outro usuário.");
        }

        if (convite.getExpiracao().isBefore(java.time.LocalDateTime.now())) {
            throw new RuntimeException("Este convite já expirou.");
        }

        return mapper.toResponse(convite);
    }

}
