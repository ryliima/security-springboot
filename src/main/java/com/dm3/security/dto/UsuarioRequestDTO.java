package com.dm3.security.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@NotNull
@NotBlank
public class UsuarioRequestDTO {

    private String nome;
    private String email;
    private String senha;

}
