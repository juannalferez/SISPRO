package com.sispro.sispro.pedidos.service;

import java.util.List;
import com.sispro.sispro.pedidos.dto.PedidoRequest;
import com.sispro.sispro.pedidos.dto.PedidoResponse;
import com.sispro.sispro.pedidos.dto.VerificacionMateriales;

public interface IPedidoService {

    PedidoResponse crearPedido(PedidoRequest request);

    PedidoResponse consultarPedido(Long idPedido);

    List<PedidoResponse> listarPedidos(Long idEstado);

    PedidoResponse cambiarEstado(Long idPedido, Long idEstado);

    VerificacionMateriales verificarMateriales(Long idPedido);

    PedidoResponse iniciarProduccion(Long idPedido, Long idUsuario);
}