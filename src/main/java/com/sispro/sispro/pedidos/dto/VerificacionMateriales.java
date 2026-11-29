package com.sispro.sispro.pedidos.dto;

import java.util.List;

public record VerificacionMateriales(
        Long idPedido,
        boolean materialesSuficientes,
        List<MaterialNecesario> materiales) {
}