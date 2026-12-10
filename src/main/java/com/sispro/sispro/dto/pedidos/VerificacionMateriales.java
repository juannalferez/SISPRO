package com.sispro.sispro.dto.pedidos;

import java.util.List;

public record VerificacionMateriales(
        Long idPedido,
        boolean materialesSuficientes,
        List<MaterialNecesario> materiales) {
}