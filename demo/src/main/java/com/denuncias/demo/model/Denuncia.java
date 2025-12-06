package com.denuncias.demo.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "denuncias")
public class Denuncia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Long id;

    @Column(unique = true, nullable = false)
    private String numeroDenuncia;

    @Enumerated(EnumType.STRING)
    private TipoViolencia tipoViolencia;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "abusador_id")
    private AbusadorInfo informacoesAbusador;

    @Lob
    @Column(nullable = false, columnDefinition = "text")
    private String conteudoCriptografado;

    @Column(nullable = false)
    private String iv; // base64

    @Column(updatable = false)
    private LocalDateTime criadoEm = LocalDateTime.now();

    @PrePersist
    public void gerarNumeroDenuncia() {
        if (this.numeroDenuncia == null) {
            this.numeroDenuncia = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
    }
}