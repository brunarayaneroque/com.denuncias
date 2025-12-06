package com.denuncias.demo.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RetornoUsuario {

    private String token;
    private int expiresIn;
}
