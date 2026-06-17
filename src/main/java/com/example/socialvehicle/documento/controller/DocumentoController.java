package com.example.socialvehicle.documento.controller;

import com.example.socialvehicle.config.anotations.CurrentUserEmail;
import com.example.socialvehicle.documento.dto.request.DocumentoRequest;
import com.example.socialvehicle.documento.dto.request.DocumentoRequestAlterar;
import com.example.socialvehicle.documento.dto.response.DocumentoResponse;
import com.example.socialvehicle.documento.service.escrita.DocumentoServiceEscrita;
import com.example.socialvehicle.documento.service.leitura.DocumentoServiceLeitura;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/documento")
@AllArgsConstructor
public class DocumentoController {

    // Injeção de dependências
    private final DocumentoServiceEscrita documentoServiceEscrita;
    private final DocumentoServiceLeitura documentoServiceLeitura;

    // -- ESCRITA --
    @PostMapping("/veiculo/{veiculoId}")
    public ResponseEntity<Void> criarDocumento(
            @PathVariable Long veiculoId,
            @RequestBody @Valid DocumentoRequest documentoRequest,
            @CurrentUserEmail String email){
        documentoServiceEscrita.saveDocumento(veiculoId, documentoRequest, email);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PatchMapping("/{documentoId}/pagar-documento")
    public ResponseEntity<Void> pagarDocumento(
            @PathVariable Long documentoId,
            @RequestBody @Valid DocumentoRequestAlterar documentoRequestAlterar,
            @CurrentUserEmail String email){
        documentoServiceEscrita.pagarDocumento(documentoId,documentoRequestAlterar,email);
        return ResponseEntity.ok().build();
    }

    // -- LEITURA --
    @GetMapping
    public ResponseEntity<Page<DocumentoResponse>> listarDocumento(
            @CurrentUserEmail String email,
            @PageableDefault(page = 0, size = 10, sort = "anoReferencia") Pageable pageable){
        Page<DocumentoResponse> documentos = documentoServiceLeitura.listarDocumentos(email, pageable);
        return ResponseEntity.ok(documentos);
    }

    @GetMapping("/{documentoId}")
    public ResponseEntity<DocumentoResponse> listarDocumentoUnico(@PathVariable Long documentoId,
                                                                  @CurrentUserEmail String email){
        return ResponseEntity.ok(documentoServiceLeitura.listarDocumentoUnico(documentoId, email));
    }

    @GetMapping("/veiculo/{veiculoId}")
    public ResponseEntity<Page<DocumentoResponse>> listarDocumentoVeiculo(
            @PathVariable Long veiculoId,
            @CurrentUserEmail String email,
            @PageableDefault(page = 0, size = 10, sort = "anoReferencia") Pageable pageable){
        Page<DocumentoResponse> documentos = documentoServiceLeitura.listarDocumentosVeiculo(veiculoId, email, pageable);
        return ResponseEntity.ok(documentos);
    }

}
