package com.denuncias.demo.mapper;

import com.denuncias.demo.model.Denuncia;
import com.denuncias.demo.model.RetornoUsuario;
import com.denuncias.demo.model.Usuario;
import com.denuncias.demo.model.dto.AuthRequest;
import com.denuncias.demo.model.dto.AuthResponse;
import com.denuncias.demo.model.dto.RequestDenuncia;
import com.denuncias.demo.model.dto.ResponseDenuncia;
import org.mapstruct.Mapper;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface DenunciasMapper {

    Denuncia toModel(RequestDenuncia requestDenuncia);

    ResponseDenuncia toResponse(Denuncia denuncia);

    default List<ResponseDenuncia> toListResponse(List<Denuncia> denuncias) {
        if (denuncias == null) {
            return List.of();
        }
        return denuncias.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    Usuario toUsuario(AuthRequest authRequest);

    AuthResponse toRetornoUsuario(RetornoUsuario retornoUsuario);
}