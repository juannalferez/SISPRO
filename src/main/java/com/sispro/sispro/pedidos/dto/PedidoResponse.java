package com.sispro.sispro.pedidos.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import com.sispro.sispro.pedidos.model.DetallePedido;

public record PedidoResponse(
        Long idPedido,
        Long idCliente,
        String cliente,
        String estado,
        String prioridad,
        LocalDateTime fechaSolicitud,
        LocalDate fechaEntrega,
        String observaciones,
        List<DetallePedido> detalles) {
}