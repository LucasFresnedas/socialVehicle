package com.example.socialvehicle.ipva.service.escrita;

import com.example.socialvehicle.ipva.dto.request.IPVARequest;
import com.example.socialvehicle.ipva.dto.request.IPVARequestAlterar;
import com.example.socialvehicle.ipva.mapper.IPVAMapper;
import com.example.socialvehicle.ipva.model.IPVA;
import com.example.socialvehicle.ipva.repository.IPVARepository;
import com.example.socialvehicle.veiculo.model.Veiculo;
import com.example.socialvehicle.veiculo.service.leitura.VeiculoServiceLeitura;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class IPVAServiceEscrita {

    // Injeção de dependência
    private final IPVARepository ipvaRepository;
    private final IPVAMapper mapper;
    private final VeiculoServiceLeitura veiculoServiceLeitura;

    // Métodos
    public void saveIPVA(IPVARequest ipvaRequest, Long idVeiculo, String email){

        // Busca o veículo
        Veiculo veiculo = veiculoServiceLeitura.findByIdEntity(idVeiculo);

        // Validação
        if (!veiculo.getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação inválida.");
        }

        // Validação
        if (ipvaRequest.getValorPago() > ipvaRequest.getValorTotal()) {
            throw new RuntimeException("O valor pago não pode ser maior do que o valor total do IPVA.");
        }

        // Inicia a construção
        IPVA ipva = mapper.toEntity(ipvaRequest);
        ipva.setVeiculo(veiculo);
        ipva.setDataRegistro(LocalDateTime.now());
        ipva.setUltimaModificacao(LocalDateTime.now());

        // Lógica de Isenção / Status
        if (ipva.getIsento() != null && ipva.getIsento()) {
            ipva.setIsento(true);
            ipva.setValorTotal(0.0);
            ipva.setValorPago(0.0);
            ipva.setStatus(IPVA.TipoStatus.PAGO);
        } else {
            ipva.setIsento(false);
            if (ipva.getValorPago() == 0) {
                ipva.setStatus(IPVA.TipoStatus.ABERTO);
            } else if (ipva.getValorPago() < ipva.getValorTotal()) {
                ipva.setStatus(IPVA.TipoStatus.PAGO_PARCIAL);
            } else {
                ipva.setStatus(IPVA.TipoStatus.PAGO);
            }
        }

        // Finaliza
        ipvaRepository.save(ipva);
    }

    public void pagarIPVA(Long idIpva, IPVARequestAlterar ipvaRequestAlterar, String email){

        IPVA ipva = ipvaRepository.findById(idIpva)
                .orElseThrow(() -> new RuntimeException("Ação inválida."));

        if (!ipva.getVeiculo().getUsuario().getEmail().equals(email)){
            throw new RuntimeException("Ação Inválida.");
        }

        // Acrescenta o valor pago com o valor adicional
        Double novoValorPagoAcumulado = ipva.getValorPago() + ipvaRequestAlterar.getValorAdicional();

        // Validação
        if (novoValorPagoAcumulado > ipva.getValorTotal()) {
            throw new RuntimeException("O valor total pago acumulado não pode ser maior do que o valor total do IPVA.");
        }

        // Seta novos dados
        ipva.setValorPago(novoValorPagoAcumulado);
        ipva.setUltimaModificacao(LocalDateTime.now());

        // Lógica do status
        if (ipva.getValorPago() == 0) {
            ipva.setStatus(IPVA.TipoStatus.ABERTO);
        } else if (ipva.getValorPago() < ipva.getValorTotal()) {
            ipva.setStatus(IPVA.TipoStatus.PAGO_PARCIAL);
        } else {
            ipva.setStatus(IPVA.TipoStatus.PAGO);
        }

        // Grava novos valores
        ipvaRepository.save(ipva);
    }

}
