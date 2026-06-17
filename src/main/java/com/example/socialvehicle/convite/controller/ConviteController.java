package com.example.socialvehicle.convite.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.convite.dto.request.ConviteRequest;
import com.example.socialvehicle.convite.dto.response.ConviteResponse;
import com.example.socialvehicle.convite.service.escrita.ConviteServiceEscrita;
import com.example.socialvehicle.convite.service.leitura.ConviteServiceLeitura;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/convite")
@AllArgsConstructor
public class ConviteController {

    private final ConviteServiceEscrita conviteServiceEscrita;
    private final ConviteServiceLeitura conviteServiceLeitura;

    // -- ESCRITA --
    @PostMapping
    public ResponseEntity<Void> criarConvite(@RequestBody @Valid ConviteRequest conviteRequest,
                                             @CurrentUserEmail String emailLogado){
        conviteServiceEscrita.saveConvite(conviteRequest, emailLogado);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarConvite(@PathVariable Long id,
                                                @CurrentUserEmail String emailLogado){
        conviteServiceEscrita.deleteConvite(id, emailLogado);
        return ResponseEntity.noContent().build();

    }

    // -- LEITURA --

    @GetMapping
    public List<ConviteResponse> listarConvites(@CurrentUserEmail String emailLogado){
        return conviteServiceLeitura.buscaConvite(emailLogado);
    }

    @GetMapping("/{id}")
    public ConviteResponse listarConviteID(@PathVariable Long id,
                                           @CurrentUserEmail String emailLogado){
        return conviteServiceLeitura.buscaConviteID(id, emailLogado);
    }

}
