package com.denuncias.demo.service.impl;

import com.denuncias.demo.model.Denuncia;
import com.denuncias.demo.model.EncryptedPayload;
import com.denuncias.demo.model.TipoViolencia;
import com.denuncias.demo.repository.DenunciasCriptografadasRepository;
import com.denuncias.demo.security.CryptoSecurity;
import com.denuncias.demo.service.DenunciasCriptografadasService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class DenunciasCriptografadasServiceImpl implements DenunciasCriptografadasService {

    private final DenunciasCriptografadasRepository repository;
    private final CryptoSecurity cryptoService;
    private final ObjectMapper objectMapper;

    @Override
    public Denuncia denunciar(Denuncia denuncia) {
        try {
            String plainJson = objectMapper.writeValueAsString(denuncia);
            EncryptedPayload payload = cryptoService.encrypt(plainJson.getBytes(StandardCharsets.UTF_8));

            Denuncia toSave = new Denuncia();
            toSave.setNumeroDenuncia(UUID.randomUUID().toString().substring(0, 8).toUpperCase());
            toSave.setTipoViolencia(denuncia.getTipoViolencia());
            toSave.setConteudoCriptografado(payload.cipherTextBase64());
            toSave.setIv(payload.ivBase64());
            toSave.setCriadoEm(LocalDateTime.now());
            return repository.save(toSave);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erro ao converter denúncia para JSON", e);
        }
    }

    @Override
    public Denuncia consultar(String numeroDenuncia) {
        return repository.findByNumeroDenuncia(numeroDenuncia)
                .orElseThrow(() -> new RuntimeException("Denúncia não encontrada"));
    }

    @Override
    public List<Denuncia> listarDenuncias(String tipoViolencia) {
        if (tipoViolencia == null) return repository.findAll();
        return repository.findByTipoViolencia(TipoViolencia.valueOf(tipoViolencia));
    }
}