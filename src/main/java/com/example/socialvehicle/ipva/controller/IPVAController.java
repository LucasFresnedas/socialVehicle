package com.example.socialvehicle.ipva.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.ipva.dto.request.IPVARequest;
import com.example.socialvehicle.ipva.dto.request.IPVARequestAlterar;
import com.example.socialvehicle.ipva.dto.response.IPVAResponse;
import com.example.socialvehicle.ipva.service.escrita.IPVAServiceEscrita;
import com.example.socialvehicle.ipva.service.leitura.IPVAServiceLeitura;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ipva")
@AllArgsConstructor
public class IPVAController {

    // Injeção de dependência
    private final IPVAServiceEscrita ipvaServiceEscrita;
    private final IPVAServiceLeitura ipvaServiceLeitura;

    // -- ESCRITA --
    @PostMapping("/veiculo/{veiculoId}")
    public ResponseEntity<Void> criarIPVA(@RequestBody @Valid IPVARequest ipvaRequest,
                                          @PathVariable Long veiculoId,
                                          @CurrentUserEmail String email){
        ipvaServiceEscrita.saveIPVA(ipvaRequest, veiculoId, email);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PatchMapping("/{idIpva}/pagar-ipva")
    public ResponseEntity<Void> pagarIPVA(
            @PathVariable Long idIpva,
            @RequestBody @Valid IPVARequestAlterar ipvaRequestAlterar,
            @CurrentUserEmail String email){
        ipvaServiceEscrita.pagarIPVA(idIpva, ipvaRequestAlterar, email);
        return ResponseEntity.ok().build();

    }

    // -- LEITURA --
    @GetMapping
    public ResponseEntity<Page<IPVAResponse>> listarIPVA(
            @CurrentUserEmail String email,
            @PageableDefault(page = 0, size = 10, sort = "anoReferencia") Pageable pageable){
        Page<IPVAResponse> ipvas = ipvaServiceLeitura.listarIPVA(email, pageable);
        return ResponseEntity.ok(ipvas);
    }

    @GetMapping("/{idIpva}")
    public ResponseEntity<IPVAResponse> ListarIPVAUnico(@PathVariable Long idIpva,
                                                        @CurrentUserEmail String email){
        return ResponseEntity.ok(ipvaServiceLeitura.listarIPVAUnico(idIpva,email));
    }

    @GetMapping("/veiculo/{veiculoId}")
    public ResponseEntity<Page<IPVAResponse>> ListarIPVAVeiculo(
            @PathVariable Long veiculoId,
            @CurrentUserEmail String email,
            @PageableDefault(page = 0, size = 10, sort = "anoReferencia") Pageable pageable){
        Page<IPVAResponse> ipvas = ipvaServiceLeitura.listarIPVAVeiculo(veiculoId, email, pageable);
        return ResponseEntity.ok(ipvas);
    }
}
