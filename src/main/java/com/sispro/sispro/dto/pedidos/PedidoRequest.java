package com.sispro.sispro.dto.pedidos;

import java.time.LocalDate;
import java.util.List;

public record PedidoRequest(
        Long idCliente,
        Long idUsuario,
        Long idPrioridad,
        LocalDate fechaEntrega,
        String observaciones,
        List<DetalleRequest> detalles) {
}