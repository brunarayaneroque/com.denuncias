package com.denuncias.demo.service;

import com.denuncias.demo.model.Denuncia;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface DenunciasCriptografadasService {

    Denuncia denunciar(Denuncia denuncia);

    @Transactional(readOnly = true)
    Denuncia consultar(String numeroDenuncia);

    @Transactional(readOnly = true)
    List<Denuncia> listarDenuncias(String tipoViolencia);
}
