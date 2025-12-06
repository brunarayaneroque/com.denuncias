package com.denuncias.demo.model.dto;

import com.denuncias.demo.model.AbusadorInfo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestDenuncia {

    @NotBlank(message = "O tipo de violência é obrigatório")
    private String tipoViolencia;

    private String descricao;

    @Valid
    @NotNull(message = "As informações do abusador são obrigatórias")
    private AbusadorInfo informacoesAbusador;

    @NotBlank(message = "O local é obrigatório")
    private String localOcorrencia;

    @NotBlank(message = "O como ocorreu é obrigatório")
    private String comoOcorreu;
}