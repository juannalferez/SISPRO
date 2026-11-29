package com.sispro.sispro.produccion.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "etapas_produccion")
@Getter
@Setter
public class EtapaProduccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtapa;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    private Integer ordenPredeterminado;

    @Column(nullable = false)
    private Boolean activa = true;
}