package com.denuncias.demo.model.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class ResponseErro {

    private int status;
    private String error;
    private String message;
    private List<String> errors;
}

