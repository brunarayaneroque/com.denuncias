package com.denuncias.demo.controller;

import com.denuncias.demo.mapper.DenunciasMapper;
import com.denuncias.demo.model.Denuncia;
import com.denuncias.demo.model.dto.RequestDenuncia;
import com.denuncias.demo.model.dto.ResponseDenuncia;
import com.denuncias.demo.service.DenunciasCriptografadasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Tag(name = "Denúncias", description = "Operações relacionadas a denúncias anônimas")
@RequiredArgsConstructor
public class DenunciasCriptografadasController {

    private final DenunciasCriptografadasService service;
    private final DenunciasMapper mapper;

    @Operation(summary = "Cria uma denúncia", description = "Endpoint público para registrar uma denúncia anônima.")
    @PostMapping("/criar/denuncia")
    public ResponseEntity<ResponseDenuncia> criarDenuncia(@RequestBody RequestDenuncia request) {
        Denuncia dadosDenuncia = service.denunciar(mapper.toModel(request));
        ResponseDenuncia response = mapper.toResponse(dadosDenuncia);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}