package com.example.socialvehicle.veiculo.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.veiculo.dto.request.VeiculoRequest;
import com.example.socialvehicle.veiculo.dto.response.VeiculoResponse;
import com.example.socialvehicle.veiculo.service.escrita.VeiculoServiceEscrita;
import com.example.socialvehicle.veiculo.service.leitura.VeiculoServiceLeitura;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/veiculo")
@AllArgsConstructor
public class VeiculoController {

    // Injeção de dependências
    private final VeiculoServiceEscrita veiculoServiceEscrita;
    private final VeiculoServiceLeitura veiculoServiceLeitura;

    // Metodos

    // -- ESCRITA --
    @PostMapping
    public ResponseEntity<Void> criarVeiculo(@RequestBody @Valid VeiculoRequest veiculoRequest,
                                             @CurrentUserEmail String email){
        veiculoServiceEscrita.saveVeiculo(veiculoRequest, email);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateveiculo(@PathVariable Long id,
                                              @RequestBody @Valid VeiculoRequest veiculoRequest,
                                              @CurrentUserEmail String email){
        veiculoServiceEscrita.updateVeiculo(id, veiculoRequest, email);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVeiculo(@PathVariable Long id,
                                              @CurrentUserEmail String email){
        veiculoServiceEscrita.deleteVeiculo(id, email);
        return ResponseEntity.noContent().build();
    }

    // -- LEITURA --
    @GetMapping
    public ResponseEntity<Page<VeiculoResponse>> listarVeiculo(
            @PageableDefault(page = 0, size = 10, sort = "modelo") Pageable pageable
    ){
        Page<VeiculoResponse> veiculos = veiculoServiceLeitura.findAll(pageable);
        return ResponseEntity.ok(veiculos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeiculoResponse> listarVeiculoID(@PathVariable Long id){
        return ResponseEntity.ok(veiculoServiceLeitura.findById(id));
    }

    @GetMapping("/garagem/{id}")
    public ResponseEntity<Page<VeiculoResponse>> listarVeiculoUsuarioID(
            @PathVariable Long id,
            @PageableDefault(page = 0, size = 10, sort = "modelo") Pageable pageable){
        Page<VeiculoResponse> veiculos = veiculoServiceLeitura.findByUsuarioId(id, pageable);
        return ResponseEntity.ok(veiculos);
    }

    @GetMapping("/buscar")
    public ResponseEntity<Page<VeiculoResponse>> listarVeiculoMontadoraModelo(
            @RequestParam(required = false) String montadora,
            @RequestParam(required = false) String modelo,
            @PageableDefault(page = 0, size = 10, sort = "modelo") Pageable pageable) {

        Page<VeiculoResponse> veiculos = veiculoServiceLeitura.buscarVeiculos(montadora, modelo, pageable);
        return ResponseEntity.ok(veiculos);
    }

}
