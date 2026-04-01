package com.dm3.security.entities;

import com.dm3.security.dto.UsuarioRequestDTO;
import com.dm3.security.entities.enums.Role;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private String email;
//    @Column(unique = true)
    private String senha;
    @Enumerated(EnumType.STRING)
    private Role role;
    
//    public Usuario(UsuarioRequestDTO usuarioRequestDTO) {
//        this.email = usuarioRequestDTO.getEmail();
//        this.nome = usuarioRequestDTO.getNome();
//        this.senha = usuarioRequestDTO.getSenha();
//        this.role = usuarioRequestDTO.getRole();
//    }
}
