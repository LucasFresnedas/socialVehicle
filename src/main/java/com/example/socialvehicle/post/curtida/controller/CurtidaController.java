package com.example.socialvehicle.post.curtida.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.post.curtida.dto.response.CurtidaResponse;
import com.example.socialvehicle.post.curtida.service.CurtidaService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/curtida")
public class CurtidaController {

    // Injeção de dependência
    private final CurtidaService curtidaService;

    // -- ESCRITA --
    @PostMapping("/post/{postId}")
    public ResponseEntity<Void> toggleCurtida(
            @PathVariable Long postId,
            @CurrentUserEmail String email) {

        curtidaService.toggleCurtida(postId, email);
        return ResponseEntity.ok().build();
    }

    // -- LEITURA --
    @GetMapping("/post/{postId}")
    public ResponseEntity<Page<CurtidaResponse>> listarCurtidasPorPost(
            @PathVariable Long postId,
            @PageableDefault(page = 0, size = 10, sort = "dataCurtida") Pageable pageable){
        Page<CurtidaResponse> curtidas = curtidaService.listarCurtidasPorPost(postId, pageable);
        return ResponseEntity.ok(curtidas);
    }
}
