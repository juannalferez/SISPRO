package com.sispro.sispro.inventario.model;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "insumos_servicio")
@Getter
@Setter
public class InsumoServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInsumoServicio;

    @Column(nullable = false)
    private Long idServicio;

    @Column(nullable = false)
    private Long idMaterial;

    @Column(nullable = false, precision = 12, scale = 3)
    private BigDecimal cantidadRequerida;
}