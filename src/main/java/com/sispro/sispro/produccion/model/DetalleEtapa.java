package com.sispro.sispro.produccion.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "detalle_etapas")
@Getter
@Setter
public class DetalleEtapa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDetalleEtapa;

    @Column(nullable = false)
    private Long idDetalle;

    @Column(nullable = false)
    private Long idEtapa;

    private Long idEncargado;

    @Column(nullable = false)
    private Integer orden;

    @Column(nullable = false, length = 20)
    private String estado;

    private LocalDateTime fechaInicio;

    private LocalDateTime fechaFin;

    @Column(length = 255)
    private String observaciones;
}