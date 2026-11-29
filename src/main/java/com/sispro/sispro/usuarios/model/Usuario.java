package com.sispro.sispro.usuarios.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 100)
    private String correo;

    @Column(nullable = false, length = 255)
    private String contrasenaHash;

    @Column(length = 20)
    private String telefono;

    @Column(nullable = false, length = 20)
    private String estadoCuenta;

    @Column(nullable = false)
    private Integer intentosFallidos = 0;

    private LocalDateTime bloqueadoHasta;
}