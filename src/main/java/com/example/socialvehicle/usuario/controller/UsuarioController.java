package com.example.socialvehicle.usuario.controller;

import com.example.socialvehicle.usuario.dto.request.AlterarSenhaRequest;
import com.example.socialvehicle.usuario.dto.request.UsuarioRequest;
import com.example.socialvehicle.usuario.dto.response.UsuarioResponse;
import com.example.socialvehicle.usuario.service.escrita.UsuarioServiceEscrita;
import com.example.socialvehicle.usuario.service.leitura.UsuarioServiceLeitura;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/usuario")
@AllArgsConstructor
public class UsuarioController {

    // Injeção de dependências
    private final UsuarioServiceEscrita usuarioServiceEscrita;
    private final UsuarioServiceLeitura usuarioServiceLeitura;

    // -- ESCRITA --
    @PostMapping("/registrar/{token}")
    public ResponseEntity<Void> criarUsuario(@RequestBody @Valid UsuarioRequest usuarioRequest, @PathVariable String token) {
        usuarioServiceEscrita.saveUsuario(usuarioRequest, token);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // CRIADO PARA USO INTERNO
    @PostMapping("/rota-interna")
    public ResponseEntity<Void> criarUsuarioInterno(@RequestBody @Valid UsuarioRequest usuarioRequest){
        usuarioServiceEscrita.criarUsuarioInterno(usuarioRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateUsuario(@PathVariable Long id, @RequestBody @Valid UsuarioRequest usuarioRequest) {
        usuarioServiceEscrita.updateUsuario(id, usuarioRequest);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/alterar-senha")
    public ResponseEntity<Void> alterarSenhaUsuario(@PathVariable Long id, @RequestBody @Valid AlterarSenhaRequest alterarSenhaRequest) {
        usuarioServiceEscrita.alterarSenha(id, alterarSenhaRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        usuarioServiceEscrita.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }

    // -- LEITURA --
    @GetMapping
    public ResponseEntity<Page<UsuarioResponse>> listarUsuario(
            @PageableDefault(page = 0, size = 10, sort = "nome") Pageable pageable
    ) {
        Page<UsuarioResponse> usuarios = usuarioServiceLeitura.findAll(pageable);
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscaUsuarioID(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioServiceLeitura.findById(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UsuarioResponse> buscaUsuarioEmail(@PathVariable String email) {
        return ResponseEntity.ok(usuarioServiceLeitura.findByEmail(email));
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UsuarioResponse> buscaUsuarioUsername(@PathVariable String username) {
        return ResponseEntity.ok(usuarioServiceLeitura.findByUsername(username));
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<Page<UsuarioResponse>> buscaUsuarioNome(@PathVariable String nome,
    @PageableDefault(page = 0, size = 10, sort = "nome") Pageable pageable) {
        Page<UsuarioResponse> usuarios =  usuarioServiceLeitura.findByName(nome, pageable);
        return ResponseEntity.ok(usuarios);
    }

}
