package com.denuncias.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "informacoesAbusador")
public class AbusadorInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Long id;

    private String nome;
    private String descricaoFisica;
    private String idadeAproximada;
    private String enderecoConhecido;
    private String contatos;
    private String outrosDetalhes;
}