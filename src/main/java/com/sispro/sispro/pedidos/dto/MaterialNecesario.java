package com.sispro.sispro.pedidos.dto;

import java.math.BigDecimal;

public record MaterialNecesario(
        Long idMaterial,
        String material,
        String unidadMedida,
        BigDecimal necesario,
        BigDecimal disponible,
        boolean suficiente,
        BigDecimal faltante) {
}