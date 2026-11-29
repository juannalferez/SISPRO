package com.sispro.sispro.pedidos.model;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "detalles_pedido")
@Getter
@Setter
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDetalle;

    @Column(nullable = false)
    private Long idPedido;

    @Column(nullable = false)
    private Long idServicio;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(length = 255)
    private String especificaciones;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentajeAvance = BigDecimal.ZERO;
}