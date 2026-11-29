package com.sispro.sispro.pedidos.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.sispro.sispro.pedidos.dto.CambioEstadoRequest;
import com.sispro.sispro.pedidos.dto.IniciarProduccionRequest;
import com.sispro.sispro.pedidos.dto.PedidoRequest;
import com.sispro.sispro.pedidos.dto.PedidoResponse;
import com.sispro.sispro.pedidos.dto.VerificacionMateriales;
import com.sispro.sispro.pedidos.service.IPedidoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final IPedidoService pedidoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse crear(@RequestBody PedidoRequest request) {
        return pedidoService.crearPedido(request);
    }

    @GetMapping
    public List<PedidoResponse> listar(@RequestParam(required = false) Long idEstado) {
        return pedidoService.listarPedidos(idEstado);
    }

    @GetMapping("/{id}")
    public PedidoResponse consultar(@PathVariable Long id) {
        return pedidoService.consultarPedido(id);
    }

    @PatchMapping("/{id}/estado")
    public PedidoResponse cambiarEstado(@PathVariable Long id, @RequestBody CambioEstadoRequest request) {
        return pedidoService.cambiarEstado(id, request.idEstado());
    }

    @GetMapping("/{id}/materiales")
    public VerificacionMateriales verificarMateriales(@PathVariable Long id) {
        return pedidoService.verificarMateriales(id);
    }

    @PostMapping("/{id}/iniciar-produccion")
    public PedidoResponse iniciarProduccion(@PathVariable Long id, @RequestBody IniciarProduccionRequest request) {
        return pedidoService.iniciarProduccion(id, request.idUsuario());
    }
}