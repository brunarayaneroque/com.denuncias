//package com.denuncias.demo.controller;
//
//import com.denuncias.demo.mapper.DenunciasMapper;
//import com.denuncias.demo.model.Denuncia;
//import com.denuncias.demo.model.dto.ResponseDenuncia;
//import com.denuncias.demo.service.DenunciasCriptografadasService;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.http.ResponseEntity;
//
//import java.util.List;
//import java.util.Objects;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//class AdminControllerTest {
//
//    @Mock
//    private DenunciasCriptografadasService service;
//    @Mock
//    private DenunciasMapper mapper;
//
//    @InjectMocks
//    private AdminController adminController;
//
//    @Test
//    void testConsultarDenuncia() {
//        String numeroDenuncia = "12345";
//        Denuncia denuncia = new Denuncia();
//
//        when(service.consultar(numeroDenuncia)).thenReturn(denuncia);
//        when(mapper.toResponse(denuncia)).thenReturn(new ResponseDenuncia());
//
//        ResponseEntity<ResponseDenuncia> response = adminController.consultarDenuncia(numeroDenuncia);
//
//        assertEquals(200, response.getStatusCode().value());
//        assertEquals(ResponseDenuncia.class, Objects.requireNonNull(response.getBody()).getClass());
//    }
//
//    @Test
//    void testListar() {
//        String tipoViolencia = "física";
//        Denuncia denuncia = new Denuncia();
//
//        when(service.listarDenuncias(tipoViolencia)).thenReturn(List.of(denuncia));
//        when(mapper.toListResponse(List.of(denuncia))).thenReturn(List.of(new ResponseDenuncia()));
//
//        ResponseEntity<List<ResponseDenuncia>> response = adminController.listar(tipoViolencia);
//
//        assertEquals(200, response.getStatusCode().value());
//        assertEquals(1, Objects.requireNonNull(response.getBody()).size());
//        assertEquals(ResponseDenuncia.class, response.getBody().get(0).getClass());
//    }
//}