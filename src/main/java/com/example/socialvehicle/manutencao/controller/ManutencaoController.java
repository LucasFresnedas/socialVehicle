package com.example.socialvehicle.manutencao.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.manutencao.dto.request.ManutencaoRequest;
import com.example.socialvehicle.manutencao.dto.response.ManutencaoResponse;
import com.example.socialvehicle.manutencao.service.escrita.ManutencaoServiceEscrita;
import com.example.socialvehicle.manutencao.service.leitura.ManutencaoServiceLeitura;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/manutencao")
public class ManutencaoController {

    // Injeção de dependências
    private final ManutencaoServiceEscrita manutencaoServiceEscrita;
    private final ManutencaoServiceLeitura manutencaoServiceLeitura;

    // -- ESCRITA --
    @PostMapping("/{veiculoId}")
    public ResponseEntity<Void> criarManutencao(
            @PathVariable Long veiculoId,
            @RequestBody @Valid ManutencaoRequest manutencaoRequest,
            @CurrentUserEmail String email){
        manutencaoServiceEscrita.saveManutencao(veiculoId, manutencaoRequest, email);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{manutencaoId}/alterar-manutencao")
    public ResponseEntity<Void> alterarManutencao(
            @PathVariable Long manutencaoId,
            @RequestBody @Valid ManutencaoRequest manutencaoRequest,
            @CurrentUserEmail String email){
        manutencaoServiceEscrita.updateManutencao(manutencaoId, manutencaoRequest, email);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{manutencaoId}")
    public ResponseEntity<Void> deletarManutencao(
            @PathVariable Long manutencaoId,
            @CurrentUserEmail String email){
        manutencaoServiceEscrita.deleteManutencao(manutencaoId, email);
        return ResponseEntity.noContent().build();
    }

    // -- LEITURA --
    @GetMapping("/veiculo/{veiculoId}")
    public ResponseEntity<Page<ManutencaoResponse>> listarManutencoes(
            @PathVariable Long veiculoId,
            @PageableDefault(page = 0, size = 10, sort = "valorPago") Pageable pageable){
        Page<ManutencaoResponse> manutencoes = manutencaoServiceLeitura.listarManutencaoVeiculo(veiculoId, pageable);
        return ResponseEntity.ok(manutencoes);
    }

    @GetMapping("/{manutencaoId}")
    public ResponseEntity<ManutencaoResponse> listarManutencaoUnica(@PathVariable Long manutencaoId){
        return ResponseEntity.ok(manutencaoServiceLeitura.listarManutencaoUnica(manutencaoId));
    }

}
