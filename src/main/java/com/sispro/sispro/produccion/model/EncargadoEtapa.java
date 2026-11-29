package com.sispro.sispro.produccion.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "encargados_etapa")
@Getter
@Setter
public class EncargadoEtapa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEncargado;

    @Column(nullable = false)
    private Long idUsuario;

    @Column(nullable = false)
    private Long idEtapa;

    @Column(nullable = false)
    private LocalDateTime fechaRegistro;

    @PrePersist
    void antesDeGuardar() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDateTime.now();
        }
    }
}