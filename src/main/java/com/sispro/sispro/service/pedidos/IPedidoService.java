package com.sispro.sispro.service.pedidos;

import java.util.List;
import com.sispro.sispro.dto.pedidos.PedidoRequest;
import com.sispro.sispro.dto.pedidos.PedidoResponse;
import com.sispro.sispro.dto.pedidos.VerificacionMateriales;

public interface IPedidoService {

    PedidoResponse crearPedido(PedidoRequest request);

    PedidoResponse consultarPedido(Long idPedido);

    List<PedidoResponse> listarPedidos(Long idEstado);

    PedidoResponse cambiarEstado(Long idPedido, Long idEstado);

    VerificacionMateriales verificarMateriales(Long idPedido);

    PedidoResponse iniciarProduccion(Long idPedido, Long idUsuario);
}