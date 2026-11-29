package com.sispro.sispro.pedidos.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "pedidos")
@Getter
@Setter
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPedido;

    @Column(nullable = false)
    private Long idCliente;

    @Column(nullable = false)
    private Long idUsuario;

    @Column(nullable = false)
    private Long idEstado;

    @Column(nullable = false)
    private Long idPrioridad;

    @Column(nullable = false)
    private LocalDateTime fechaSolicitud;

    private LocalDate fechaEntrega;

    @Column(length = 255)
    private String observaciones;

    @PrePersist
    void antesDeGuardar() {
        if (fechaSolicitud == null) {
            fechaSolicitud = LocalDateTime.now();
        }
    }
}