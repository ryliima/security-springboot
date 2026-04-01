package com.dm3.security.dto;

import com.dm3.security.entities.Usuario;
import lombok.Data;

@Data
public class UsuarioResponseDTO {

        private String nome;
        private String email;

        public UsuarioResponseDTO(Usuario usuario) {
                this.nome = usuario.getNome();
                this.email = usuario.getEmail();
        }
}
