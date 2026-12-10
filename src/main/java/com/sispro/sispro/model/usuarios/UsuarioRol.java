package com.sispro.sispro.model.usuarios;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "usuario_rol")
@Getter
@Setter
public class UsuarioRol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuarioRol;

    @Column(nullable = false)
    private Long idUsuario;

    @Column(nullable = false)
    private Long idRol;
}