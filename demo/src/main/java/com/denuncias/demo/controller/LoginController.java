package com.denuncias.demo.controller;

import com.denuncias.demo.mapper.DenunciasMapper;
import com.denuncias.demo.model.RetornoUsuario;
import com.denuncias.demo.model.dto.AuthRequest;
import com.denuncias.demo.model.dto.AuthResponse;
import com.denuncias.demo.service.UsuarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Autenticação", description = "Operações relacionadas a autenticação")
public class LoginController {

    private final UsuarioService usuarioService;
    private final DenunciasMapper mapper;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {
        RetornoUsuario retornoUsuario = usuarioService.logar(mapper.toUsuario(authRequest));
        AuthResponse response = mapper.toRetornoUsuario(retornoUsuario);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
