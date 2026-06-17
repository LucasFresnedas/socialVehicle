package com.example.socialvehicle.upgrade.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.upgrade.dto.request.UpgradeRequest;
import com.example.socialvehicle.upgrade.dto.response.UpgradeResponse;
import com.example.socialvehicle.upgrade.service.escrita.UpgradeServiceEscrita;
import com.example.socialvehicle.upgrade.service.leitura.UpgradeServiceLeitura;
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
@RequestMapping("/upgrade")
public class UpgradeController {

    // Injeção de dependências
    private final UpgradeServiceEscrita upgradeServiceEscrita;
    private final UpgradeServiceLeitura upgradeServiceLeitura;

    // -- ESCRITA --
    @PostMapping("/{veiculoId}")
    public ResponseEntity<Void> criarUpgrade(@PathVariable Long veiculoId,
                                             @RequestBody @Valid UpgradeRequest upgradeRequest,
                                             @CurrentUserEmail String email){
        upgradeServiceEscrita.saveUpgrade(veiculoId, upgradeRequest, email);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{upgradeId}/alterar-upgrade")
    public ResponseEntity<Void> alterarUpgrade(@PathVariable Long upgradeId,
                                               @RequestBody @Valid UpgradeRequest upgradeRequest,
                                               @CurrentUserEmail String email){
        upgradeServiceEscrita.updateUpgrade(upgradeId, upgradeRequest, email);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{upgradeId}")
    public ResponseEntity<Void> deletarUpgrade(@PathVariable Long upgradeId,
                                               @CurrentUserEmail String email){
        upgradeServiceEscrita.deleteUpgrade(upgradeId, email);
        return ResponseEntity.noContent().build();
    }

    // -- LEITURA --
    @GetMapping("/veiculo/{veiculoId}")
    public ResponseEntity<Page<UpgradeResponse>> listarUpgrades(
            @PathVariable Long veiculoId,
            @PageableDefault(page = 0, size = 10, sort = "valorPago") Pageable pageable){
        Page<UpgradeResponse> upgrades = upgradeServiceLeitura.listarUpgradesVeiculo(veiculoId, pageable);
        return ResponseEntity.ok(upgrades);
    }

    @GetMapping("/{upgradeId}")
    public ResponseEntity<UpgradeResponse> listarUpgradeUnico(@PathVariable Long upgradeId){
        return ResponseEntity.ok(upgradeServiceLeitura.listarUpgradeUnico(upgradeId));
    }
}
