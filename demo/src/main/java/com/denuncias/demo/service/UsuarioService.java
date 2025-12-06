package com.denuncias.demo.service;

import com.denuncias.demo.model.Denuncia;
import com.denuncias.demo.model.RetornoUsuario;
import com.denuncias.demo.model.Usuario;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface UsuarioService {

    RetornoUsuario logar(Usuario usuario);
}
