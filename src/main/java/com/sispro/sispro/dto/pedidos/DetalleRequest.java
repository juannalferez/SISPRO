package com.sispro.sispro.dto.pedidos;

public record DetalleRequest(Long idServicio, Integer cantidad, String especificaciones) {
}