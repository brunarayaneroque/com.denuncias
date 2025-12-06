package com.denuncias.demo.repository;

import com.denuncias.demo.model.Denuncia;
import com.denuncias.demo.model.TipoViolencia;
import com.denuncias.demo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
}