package com.sispro.sispro.dto.produccion;

import java.time.LocalDateTime;

public record EtapaPedidoResponse(
        Long idDetalleEtapa,
        Long idDetalle,
        String servicio,
        String etapa,
        Integer orden,
        String estado,
        String encargado,
        LocalDateTime fechaInicio,
        LocalDateTime fechaFin,
        String observaciones) {
}