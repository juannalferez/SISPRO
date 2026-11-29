package com.sispro.sispro.produccion.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "servicio_etapa")
@Getter
@Setter
public class ServicioEtapa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idServicioEtapa;

    @Column(nullable = false)
    private Long idServicio;

    @Column(nullable = false)
    private Long idEtapa;

    @Column(nullable = false)
    private Integer orden;
}