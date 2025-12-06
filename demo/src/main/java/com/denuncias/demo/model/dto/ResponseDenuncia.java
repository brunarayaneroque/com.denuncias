package com.denuncias.demo.model.dto;

import com.denuncias.demo.model.Denuncia;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDenuncia {

    private Denuncia denuncia;
}
