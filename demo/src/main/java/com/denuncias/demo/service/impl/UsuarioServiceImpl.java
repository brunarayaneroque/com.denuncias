package com.denuncias.demo.service.impl;

import com.denuncias.demo.handler.exception.TecnicoException;
import com.denuncias.demo.model.Denuncia;
import com.denuncias.demo.model.RetornoUsuario;
import com.denuncias.demo.model.TipoViolencia;
import com.denuncias.demo.model.Usuario;
import com.denuncias.demo.repository.UsuarioRepository;
import com.denuncias.demo.service.JwtService;
import com.denuncias.demo.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public RetornoUsuario logar(Usuario usuario) {

        if (!usuario.isAtivo()) {
            throw new TecnicoException("Usuário ainda não foi aprovado.");
        }

        Usuario usuarioBanco = repository.findByEmail(usuario.getEmail())
                .orElseThrow(() -> new TecnicoException("Erro no usuário ou senha."));

        if (!passwordEncoder.matches(usuario.getSenha(), usuarioBanco.getSenha())) {
            throw new TecnicoException("Erro no usuário ou senha.");
        }

        String token = jwtService.gerarToken(usuario.getEmail());
        return new RetornoUsuario(token, 3600);
    }
}
