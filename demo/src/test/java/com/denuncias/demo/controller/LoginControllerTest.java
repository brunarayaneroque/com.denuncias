//package com.denuncias.demo.controller;
//
//import com.denuncias.demo.mapper.DenunciasMapper;
//import com.denuncias.demo.model.RetornoUsuario;
//import com.denuncias.demo.model.Usuario;
//import com.denuncias.demo.model.dto.AuthRequest;
//import com.denuncias.demo.model.dto.AuthResponse;
//import com.denuncias.demo.service.UsuarioService;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.util.Objects;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//class LoginControllerTest {
//
//    @Mock
//    private UsuarioService usuarioService;
//
//    @Mock
//    private DenunciasMapper mapper;
//
//    @InjectMocks
//    private LoginController loginController;
//
//    @Test
//    void testLogin() {
//        Usuario usuario = new Usuario();
//        AuthRequest authRequest = new AuthRequest();
//
//        when(mapper.toUsuario(authRequest)).thenReturn(usuario);
//        RetornoUsuario retornoUsuario = new RetornoUsuario();
//        when(usuarioService.logar(usuario)).thenReturn(retornoUsuario);
//
//        verify(usuarioService).logar(usuario);
//        assertEquals(200, loginController.login(authRequest).getStatusCode().value());
//        assertEquals(AuthResponse.class, Objects.requireNonNull(loginController.login(authRequest).getBody()).getClass());
//    }
//}