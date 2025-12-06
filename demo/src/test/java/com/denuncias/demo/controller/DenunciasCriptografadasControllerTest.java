//package com.denuncias.demo.controller;
//
//
//import com.denuncias.demo.mapper.DenunciasMapper;
//import com.denuncias.demo.model.Denuncia;
//import com.denuncias.demo.model.dto.RequestDenuncia;
//import com.denuncias.demo.model.dto.ResponseDenuncia;
//import com.denuncias.demo.service.DenunciasCriptografadasService;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.http.ResponseEntity;
//
//import java.util.Objects;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//class DenunciasCriptografadasControllerTest {
//
//    @Mock
//    private DenunciasCriptografadasService service;
//    @Mock
//    private DenunciasMapper mapper;
//
//    @InjectMocks
//    private DenunciasCriptografadasController controller;
//
//    @Test
//    void testCriarDenuncia() {
//        RequestDenuncia request = new RequestDenuncia();
//        Denuncia denuncia = new Denuncia();
//
//        when(mapper.toModel(request)).thenReturn(denuncia);
//        when(service.denunciar(denuncia)).thenReturn(denuncia);
//        when(mapper.toResponse(denuncia)).thenReturn(new ResponseDenuncia());
//
//        ResponseEntity<ResponseDenuncia> response = controller.criarDenuncia(request);
//
//        assertEquals(201, response.getStatusCode().value());
//        assertEquals(ResponseDenuncia.class, Objects.requireNonNull(response.getBody()).getClass());
//    }
//}