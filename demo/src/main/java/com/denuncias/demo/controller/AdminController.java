package com.denuncias.demo.controller;

import com.denuncias.demo.mapper.DenunciasMapper;
import com.denuncias.demo.model.Denuncia;
import com.denuncias.demo.model.dto.ResponseDenuncia;
import com.denuncias.demo.service.DenunciasCriptografadasService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Administração", description = "Consultas de denúncias (somente autenticado)")
@RequiredArgsConstructor
public class AdminController {

    private final DenunciasCriptografadasService service;
    private final DenunciasMapper mapper;

    @GetMapping("/consultar")
    public ResponseEntity<ResponseDenuncia> consultarDenuncia(@RequestParam String numeroDenuncia) {
        Denuncia denuncia = service.consultar(numeroDenuncia);
        return ResponseEntity.ok(mapper.toResponse(denuncia));
    }

    @GetMapping("/denuncias")
    public ResponseEntity<List<ResponseDenuncia>> listar(@RequestParam(required = false) String tipoViolencia) {
        List<Denuncia> denuncias = service.listarDenuncias(tipoViolencia);
        return ResponseEntity.ok(mapper.toListResponse(denuncias));
    }
}