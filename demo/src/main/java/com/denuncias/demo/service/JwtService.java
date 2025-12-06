package com.denuncias.demo.service;

public interface JwtService {

    /**
     * Gera um token JWT para o e-mail informado.
     */
    String gerarToken(String email);

    /**
     * Extrai o e-mail (subject) de dentro do token JWT.
     */
    String extrairEmail(String token);

    /**
     * Valida se o token é válido para o e-mail informado.
     */
    boolean tokenValido(String token, String email);
}