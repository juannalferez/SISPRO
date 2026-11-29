package com.sispro.sispro.pedidos.dto;

public record DetalleRequest(Long idServicio, Integer cantidad, String especificaciones) {
}