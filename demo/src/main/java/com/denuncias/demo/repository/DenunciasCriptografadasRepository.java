package com.denuncias.demo.repository;

import com.denuncias.demo.model.Denuncia;
import com.denuncias.demo.model.TipoViolencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DenunciasCriptografadasRepository extends JpaRepository<Denuncia, Long> {

    Optional<Denuncia> findByNumeroDenuncia(String numeroDenuncia);

    List<Denuncia> findByTipoViolencia(TipoViolencia tipoViolencia);
}
